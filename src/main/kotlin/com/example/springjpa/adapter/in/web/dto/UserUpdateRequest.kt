package com.example.springjpa.adapter.in.web.dto

data class UserUpdateRequest(
    val email: String,
    val firstName: String,
    val lastName: String,
    val isActive: Boolean
)