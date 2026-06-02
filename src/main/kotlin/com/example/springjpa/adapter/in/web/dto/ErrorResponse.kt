package com.example.springjpa.adapter.in.web.dto

data class ErrorResponse(
    val status: Int,
    val error: String,
    val message: String
)