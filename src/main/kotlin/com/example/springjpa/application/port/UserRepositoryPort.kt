package com.example.springjpa.application.port

import com.example.springjpa.domain.User

interface UserRepositoryPort {
    fun save(user: User): User
    fun findById(id: Long): User?
    fun findAll(): List<User>
    fun update(user: User): User
    fun deleteById(id: Long)
    fun existsByEmail(email: String): Boolean
    fun findByEmail(email: String): User?
}