package com.example.springjpa.adapter.out.mock

import com.example.springjpa.application.port.DishRepositoryPort
import com.example.springjpa.domain.Dish
import java.math.BigDecimal
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

class DishMockRepository : DishRepositoryPort {
    private val storage = ConcurrentHashMap<Long, Dish>()
    private val idGenerator = AtomicLong(1)

    override fun save(dish: Dish): Dish {
        val id = idGenerator.getAndIncrement()
        val saved = dish.copy(id = id)
        storage[id] = saved
        return saved
    }

    override fun findById(id: Long): Dish? = storage[id]

    override fun findAll(): List<Dish> = storage.values.toList()

    override fun update(dish: Dish): Dish {
        require(storage.containsKey(dish.id)) { "Dish with id ${dish.id} not found" }
        storage[dish.id] = dish
        return dish
    }

    override fun deleteById(id: Long) {
        storage.remove(id)
    }

    override fun findAvailableCheaperThan(maxPrice: BigDecimal): List<Dish> =
        storage.values.filter { it.isAvailable && it.price < maxPrice }
            .sortedBy { it.price }

    override fun findByName(name: String): Dish? =
        storage.values.find { it.name.equals(name, ignoreCase = true) }

    override fun findByNameContaining(namePart: String): List<Dish> =
        storage.values.filter { it.name.contains(namePart, ignoreCase = true) }
}