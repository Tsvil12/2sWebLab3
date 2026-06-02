package com.example.springjpa.application.service

import com.example.springjpa.application.port.DishRepositoryPort
import com.example.springjpa.domain.Dish
import org.springframework.stereotype.Service

@Service
class DishService(
    private val dishRepository: DishRepositoryPort
) {
    fun createOrReturn(dish: Dish): Pair<Dish, Boolean> {
        val existing = dishRepository.findByName(dish.name)
        return if (existing != null) {
            Pair(existing, false)
        } else {
            Pair(dishRepository.save(dish), true)
        }
    }

    fun findById(id: Long): Dish? = dishRepository.findById(id)

    fun findAll(namePart: String?): List<Dish> {
        return if (namePart != null) {
            dishRepository.findByNameContaining(namePart)
        } else {
            dishRepository.findAll()
        }
    }

    fun update(dish: Dish): Dish = dishRepository.update(dish)
    fun deleteById(id: Long) = dishRepository.deleteById(id)
}