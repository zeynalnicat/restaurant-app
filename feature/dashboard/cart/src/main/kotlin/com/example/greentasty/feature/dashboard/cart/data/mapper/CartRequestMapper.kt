package com.example.greentasty.feature.dashboard.cart.data.mapper

import com.example.greentasty.feature.dashboard.cart.data.model.OrderItemDto
import com.example.greentasty.feature.dashboard.cart.data.model.OrderRequestDto
import com.example.greentasty.feature.dashboard.cart.domain.model.Order
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderItem

fun Order.toDto(): OrderRequestDto {
    return OrderRequestDto(
        items = items.map { it.toDto() }
    )
}

fun OrderItem.toDto(): OrderItemDto {
    return OrderItemDto(
        dishId = dishId,
        quantity = quantity
    )
}