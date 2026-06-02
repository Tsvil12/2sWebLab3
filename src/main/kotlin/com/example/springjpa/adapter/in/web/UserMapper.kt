package com.example.springjpa.adapter.in.web.dto

import com.example.springjpa.adapter.in.web.dto.UserCreateRequest
import com.example.springjpa.adapter.in.web.dto.UserResponse
import com.example.springjpa.adapter.in.web.dto.UserUpdateRequest
import com.example.springjpa.domain.User

object UserMapper {
    fun toDomain(request: UserCreateRequest): User {
        return User(
            email = request.email,
            firstName = request.firstName,
            lastName = request.lastName,
            isActive = request.isActive
        )
    }

    fun toDomain(id: Long, request: UserUpdateRequest): User {
        return User(
            id = id,
            email = request.email,
            firstName = request.firstName,
            lastName = request.lastName,
            isActive = request.isActive
        )
    }

    fun toResponse(user: User): UserResponse {
        return UserResponse(
            id = user.id,
            email = user.email,
            firstName = user.firstName,
            lastName = user.lastName,
            isActive = user.isActive
        )
    }
}