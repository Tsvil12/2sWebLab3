package com.example.springjpa.adapter.in.web

import com.example.springjpa.adapter.in.web.dto.UserDto
import com.example.springjpa.domain.User

object UserMapper {
    fun toDomain(dto: UserDto): User {
        return User(
            id = dto.id ?: 0,
            email = dto.email,
            firstName = dto.firstName,
            lastName = dto.lastName,
            isActive = dto.isActive
        )
    }

    fun toDto(user: User): UserDto {
        return UserDto(
            id = user.id,
            email = user.email,
            firstName = user.firstName,
            lastName = user.lastName,
            isActive = user.isActive
        )
    }
}
