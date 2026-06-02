package com.example.springjpa.application.service

import com.example.springjpa.application.port.UserRepositoryPort
import com.example.springjpa.domain.User
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepositoryPort
) {
    fun createOrReturn(user: User): Pair<User, Boolean> {
        val existing = userRepository.findByEmail(user.email)
        return if (existing != null) {
            Pair(existing, false)
        } else {
            Pair(userRepository.save(user), true)
        }
    }

    fun findById(id: Long): User? = userRepository.findById(id)
    fun findAll(): List<User> = userRepository.findAll()
    fun update(user: User): User = userRepository.update(user)
    fun deleteById(id: Long) = userRepository.deleteById(id)
}