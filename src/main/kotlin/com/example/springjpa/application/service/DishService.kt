package com.example.springjpa.application.service

import com.example.springjpa.application.port.DishRepositoryPort
import com.example.springjpa.domain.Dish
import java.math.BigDecimal

@Service
class DishService(
    private val dishRepository: DishRepositoryPort
) {
    fun create(dish: Dish): Dish {
        return dishRepository.save(dish)
    }

    fun findById(id: Long): Dish? {
        return dishRepository.findById(id)
    }

    fun findAll(): List<Dish> {
        return dishRepository.findAll()
    }

    fun update(dish: Dish): Dish {
        return dishRepository.update(dish)
    }

    fun deleteById(id: Long) {
        dishRepository.deleteById(id)
    }

    fun findAvailableCheaperThan(maxPrice: BigDecimal): List<Dish> {
        return dishRepository.findAvailableCheaperThan(maxPrice)
    }
}
