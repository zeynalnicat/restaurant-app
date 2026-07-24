package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.Serializable


@Serializable
data class CreateOrderRequestDto(
    val items: List<OrderItemDto>,
)


