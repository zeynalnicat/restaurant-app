package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.Serializable


@Serializable
data class CreateOrderRequestDto(
    val items: List<OrderItemDto>,
)


@Serializable
data class OrderItemDto(
    val dishId: String,
    val quantity: Int,

)