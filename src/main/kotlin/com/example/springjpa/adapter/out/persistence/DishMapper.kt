package com.example.springjpa.adapter.out.persistence

import com.example.springjpa.adapter.out.persistence.entity.DishEntity
import com.example.springjpa.domain.Dish

object DishEntityMapper {
    fun toDomain(entity: DishEntity): Dish {
        return Dish(
            id = entity.id,
            name = entity.name,
            description = entity.description,
            price = entity.price,
            isAvailable = entity.isAvailable
        )
    }

    fun toEntity(domain: Dish): DishEntity {
        return DishEntity(
            id = domain.id,
            name = domain.name,
            description = domain.description,
            price = domain.price,
            isAvailable = domain.isAvailable
        )
    }
}