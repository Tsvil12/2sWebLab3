package com.example.springjpa.adapter.in.web.dto

import java.math.BigDecimal

data class DishResponse(
    val id: Long,
    val name: String,
    val description: String,
    val price: BigDecimal,
    val isAvailable: Boolean
)