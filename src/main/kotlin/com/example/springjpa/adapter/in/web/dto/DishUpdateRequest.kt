package com.example.springjpa.adapter.in.web.dto

import java.math.BigDecimal

data class DishUpdateRequest(
    val name: String,
    val description: String,
    val price: BigDecimal,
    val isAvailable: Boolean
)