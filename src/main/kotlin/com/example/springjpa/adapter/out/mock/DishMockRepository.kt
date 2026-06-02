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
        val newId = idGenerator.getAndIncrement()
        val savedDish = dish.copy(id = newId)
        storage[newId] = savedDish
        return savedDish
    }

    override fun findById(id: Long): Dish? {
        return storage[id]
    }

    override fun findAll(): List<Dish> {
        return storage.values.toList()
    }

    override fun update(dish: Dish): Dish {
        require(storage.containsKey(dish.id)) { "Dish with id  not found" }
        storage[dish.id] = dish
        return dish
    }

    override fun deleteById(id: Long) {
        storage.remove(id)
    }

    override fun findAvailableCheaperThan(maxPrice: BigDecimal): List<Dish> {
        return storage.values.filter { it.isAvailable && it.price < maxPrice }
            .sortedBy { it.price }
    }
}
