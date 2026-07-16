package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.OrderItemDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel

fun OrderDishModel.toRequestDto(): OrderItemDto {
    return OrderItemDto(
        dishId = this.dishId,
        quantity = this.quantity
    )

}