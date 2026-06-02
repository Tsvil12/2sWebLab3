package com.example.springjpa.adapter.in.web.dto

import com.example.springjpa.adapter.in.web.dto.DishCreateRequest
import com.example.springjpa.adapter.in.web.dto.DishResponse
import com.example.springjpa.adapter.in.web.dto.DishUpdateRequest
import com.example.springjpa.domain.Dish

object DishMapper {
    fun toDomain(request: DishCreateRequest): Dish {
        return Dish(
            name = request.name,
            description = request.description,
            price = request.price,
            isAvailable = request.isAvailable
        )
    }

    fun toDomain(id: Long, request: DishUpdateRequest): Dish {
        return Dish(
            id = id,
            name = request.name,
            description = request.description,
            price = request.price,
            isAvailable = request.isAvailable
        )
    }

    fun toResponse(dish: Dish): DishResponse {
        return DishResponse(
            id = dish.id,
            name = dish.name,
            description = dish.description,
            price = dish.price,
            isAvailable = dish.isAvailable
        )
    }
}