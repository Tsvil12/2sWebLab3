package com.example.springjpa.application.service

import com.example.springjpa.application.port.UserRepositoryPort
import com.example.springjpa.domain.User

@Service
class UserService(
    private val userRepository: UserRepositoryPort
) {
    fun create(user: User): User {
        if (userRepository.existsByEmail(user.email)) {
            throw IllegalArgumentException("User with email  already exists")
        }
        return userRepository.save(user)
    }

    fun findById(id: Long): User? {
        return userRepository.findById(id)
    }

    fun findAll(): List<User> {
        return userRepository.findAll()
    }

    fun update(user: User): User {
        return userRepository.update(user)
    }

    fun deleteById(id: Long) {
        userRepository.deleteById(id)
    }
}
