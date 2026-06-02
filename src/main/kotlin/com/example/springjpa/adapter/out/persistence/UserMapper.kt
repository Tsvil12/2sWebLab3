package com.example.springjpa.adapter.out.persistence

import com.example.springjpa.adapter.out.persistence.entity.UserEntity
import com.example.springjpa.domain.User

object UserEntityMapper {
    fun toDomain(entity: UserEntity): User {
        return User(
            id = entity.id,
            email = entity.email,
            firstName = entity.firstName,
            lastName = entity.lastName,
            isActive = entity.isActive
        )
    }

    fun toEntity(domain: User): UserEntity {
        return UserEntity(
            id = domain.id,
            email = domain.email,
            firstName = domain.firstName,
            lastName = domain.lastName,
            isActive = domain.isActive
        )
    }
}