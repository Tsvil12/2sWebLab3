package com.example.springjpa.adapter.in.web

import com.example.springjpa.adapter.in.web.dto.DishDto
import com.example.springjpa.domain.Dish

object DishMapper {
    fun toDomain(dto: DishDto): Dish {
        return Dish(
            id = dto.id ?: 0,
            name = dto.name,
            description = dto.description,
            price = dto.price,
            isAvailable = dto.isAvailable
        )
    }

    fun toDto(dish: Dish): DishDto {
        return DishDto(
            id = dish.id,
            name = dish.name,
            description = dish.description,
            price = dish.price,
            isAvailable = dish.isAvailable
        )
    }
}
