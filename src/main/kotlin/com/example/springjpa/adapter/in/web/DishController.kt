package com.example.springjpa.adapter.in.web

import com.example.springjpa.adapter.in.web.dto.DishDto
import com.example.springjpa.application.service.DishService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.math.BigDecimal

@RestController
@RequestMapping("/api/v1/dishes")
class DishController(
    private val dishService: DishService
) {
    @PostMapping
    fun createDish(@RequestBody dishDto: DishDto): ResponseEntity<DishDto> {
        val dish = DishMapper.toDomain(dishDto)
        val created = dishService.create(dish)
        return ResponseEntity.status(HttpStatus.CREATED).body(DishMapper.toDto(created))
    }

    @GetMapping("/{id}")
    fun getDish(@PathVariable id: Long): ResponseEntity<DishDto> {
        val dish = dishService.findById(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(DishMapper.toDto(dish))
    }

    @GetMapping
    fun getAllDishes(@RequestParam(required = false) namePart: String?): List<DishDto> {
        val dishes = if (namePart != null) {
            // ильтрация через JPQL будет в JPA-версии, пока фильтруем в памяти
            dishService.findAll().filter { it.name.contains(namePart, ignoreCase = true) }
        } else {
            dishService.findAll()
        }
        return dishes.map { DishMapper.toDto(it) }
    }

    @PutMapping("/{id}")
    fun updateDish(@PathVariable id: Long, @RequestBody dishDto: DishDto): ResponseEntity<DishDto> {
        if (dishService.findById(id) == null) return ResponseEntity.notFound().build()
        val dish = DishMapper.toDomain(dishDto.copy(id = id))
        val updated = dishService.update(dish)
        return ResponseEntity.ok(DishMapper.toDto(updated))
    }

    @DeleteMapping("/{id}")
    fun deleteDish(@PathVariable id: Long): ResponseEntity<Void> {
        if (dishService.findById(id) == null) return ResponseEntity.notFound().build()
        dishService.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}
