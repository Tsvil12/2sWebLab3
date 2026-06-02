package com.example.springjpa.adapter.in.web

import com.example.springjpa.adapter.in.web.dto.UserDto
import com.example.springjpa.application.service.UserService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/users")
class UserController(
    private val userService: UserService
) {
    @PostMapping
    fun createUser(@RequestBody userDto: UserDto): ResponseEntity<UserDto> {
        val user = UserMapper.toDomain(userDto)
        val created = userService.create(user)
        return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toDto(created))
    }

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: Long): ResponseEntity<UserDto> {
        val user = userService.findById(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(UserMapper.toDto(user))
    }

    @GetMapping
    fun getAllUsers(): List<UserDto> {
        return userService.findAll().map { UserMapper.toDto(it) }
    }

    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: Long, @RequestBody userDto: UserDto): ResponseEntity<UserDto> {
        if (userService.findById(id) == null) return ResponseEntity.notFound().build()
        val user = UserMapper.toDomain(userDto.copy(id = id))
        val updated = userService.update(user)
        return ResponseEntity.ok(UserMapper.toDto(updated))
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: Long): ResponseEntity<Void> {
        if (userService.findById(id) == null) return ResponseEntity.notFound().build()
        userService.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}
