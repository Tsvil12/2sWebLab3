package com.example.springjpa.adapter.in.web.dto

import com.example.springjpa.adapter.in.web.dto.DishCreateRequest
import com.example.springjpa.adapter.in.web.dto.DishResponse
import com.example.springjpa.adapter.in.web.dto.DishUpdateRequest
import com.example.springjpa.application.service.DishService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/dishes")
class DishController(
    private val dishService: DishService
) {
    @PostMapping
    fun createDish(@RequestBody request: DishCreateRequest): ResponseEntity<DishResponse> {
        val dish = DishMapper.toDomain(request)
        val (createdDish, isNew) = dishService.createOrReturn(dish)
        val status = if (isNew) HttpStatus.CREATED else HttpStatus.OK
        return ResponseEntity.status(status).body(DishMapper.toResponse(createdDish))
    }

    @GetMapping("/{id}")
    fun getDish(@PathVariable id: Long): ResponseEntity<DishResponse> {
        val dish = dishService.findById(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(DishMapper.toResponse(dish))
    }

    @GetMapping
    fun getAllDishes(@RequestParam(required = false) namePart: String?): List<DishResponse> =
        dishService.findAll(namePart).map { DishMapper.toResponse(it) }

    @PutMapping("/{id}")
    fun updateDish(@PathVariable id: Long, @RequestBody request: DishUpdateRequest): ResponseEntity<DishResponse> {
        if (dishService.findById(id) == null) return ResponseEntity.notFound().build()
        val dish = DishMapper.toDomain(id, request)
        val updated = dishService.update(dish)
        return ResponseEntity.ok(DishMapper.toResponse(updated))
    }

    @DeleteMapping("/{id}")
    fun deleteDish(@PathVariable id: Long): ResponseEntity<Void> {
        if (dishService.findById(id) == null) return ResponseEntity.notFound().build()
        dishService.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}