package com.example.springjpa.adapter.in.web.dto

data class UserDto(
    val id: Long? = null,
    val email: String,
    val firstName: String,
    val lastName: String,
    val isActive: Boolean = true
)
