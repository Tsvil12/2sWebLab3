package com.example.springjpa.adapter.in.web.dto

import com.example.springjpa.adapter.in.web.dto.UserCreateRequest
import com.example.springjpa.adapter.in.web.dto.UserResponse
import com.example.springjpa.adapter.in.web.dto.UserUpdateRequest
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
    fun createUser(@RequestBody request: UserCreateRequest): ResponseEntity<UserResponse> {
        val user = UserMapper.toDomain(request)
        val (createdUser, isNew) = userService.createOrReturn(user)
        val status = if (isNew) HttpStatus.CREATED else HttpStatus.OK
        return ResponseEntity.status(status).body(UserMapper.toResponse(createdUser))
    }

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: Long): ResponseEntity<UserResponse> {
        val user = userService.findById(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(UserMapper.toResponse(user))
    }

    @GetMapping
    fun getAllUsers(): List<UserResponse> =
        userService.findAll().map { UserMapper.toResponse(it) }

    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: Long, @RequestBody request: UserUpdateRequest): ResponseEntity<UserResponse> {
        if (userService.findById(id) == null) return ResponseEntity.notFound().build()
        val user = UserMapper.toDomain(id, request)
        val updated = userService.update(user)
        return ResponseEntity.ok(UserMapper.toResponse(updated))
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: Long): ResponseEntity<Void> {
        if (userService.findById(id) == null) return ResponseEntity.notFound().build()
        userService.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}