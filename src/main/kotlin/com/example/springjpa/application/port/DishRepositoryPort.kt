package com.example.springjpa.application.port

import com.example.springjpa.domain.Dish
import java.math.BigDecimal

interface DishRepositoryPort {
    fun save(dish: Dish): Dish
    fun findById(id: Long): Dish?
    fun findAll(): List<Dish>
    fun update(dish: Dish): Dish
    fun deleteById(id: Long)
    fun findAvailableCheaperThan(maxPrice: BigDecimal): List<Dish>
    fun findByName(name: String): Dish?
    fun findByNameContaining(namePart: String): List<Dish>
}