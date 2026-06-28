package com.example.greentasty.feature.dashboard.cart.data.model

import kotlinx.serialization.Serializable

@Serializable
data class OrderRequestDto(
    val items: List<OrderItemDto>
)

@Serializable
data class OrderItemDto(
    val dishId: String,
    val quantity: Int
)