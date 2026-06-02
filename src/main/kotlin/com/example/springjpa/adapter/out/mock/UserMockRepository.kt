package com.example.springjpa.adapter.out.mock

import com.example.springjpa.application.port.UserRepositoryPort
import com.example.springjpa.domain.User
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

class UserMockRepository : UserRepositoryPort {
    private val storage = ConcurrentHashMap<Long, User>()
    private val idGenerator = AtomicLong(1)

    override fun save(user: User): User {
        val id = idGenerator.getAndIncrement()
        val saved = user.copy(id = id)
        storage[id] = saved
        return saved
    }

    override fun findById(id: Long): User? = storage[id]

    override fun findAll(): List<User> = storage.values.toList()

    override fun update(user: User): User {
        require(storage.containsKey(user.id)) { "User with id ${user.id} not found" }
        storage[user.id] = user
        return user
    }

    override fun deleteById(id: Long) {
        storage.remove(id)
    }

    override fun existsByEmail(email: String): Boolean =
        storage.values.any { it.email == email }

    override fun findByEmail(email: String): User? =
        storage.values.find { it.email == email }
}