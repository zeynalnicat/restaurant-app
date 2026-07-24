package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.DishSearchResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.model.OrderItemDto
import com.example.greentasty.feature.dashboard.reservations.data.model.ReservationOrderResponseDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationOrderModel


fun DishSearchResponseModel.toModel(): OrderDishModel {
    return OrderDishModel(
        dishId = dishId ?: "",
        name = name ?: "",
        description = description ?: "",
        imageUrl = imageUrl ?: "",
        price = price ?: 0.0,
        quantity = 1
    )
}

fun OrderItemDto.toModel(): OrderDishModel {
    return OrderDishModel(
        dishId = dishId ?: "",
        name = name ?: "",
        description = "",
        imageUrl = imageUrl ?: "",
        price = price ?: 0.0,
        quantity = quantity ?: 1
    )
}


fun ReservationOrderResponseDto.toModel(): ReservationOrderModel {
    return ReservationOrderModel(
        orderId = orderId ?: "",
        dishId = dishId ?: "",
        customerName = customerName ?: "",
        tableNumber = tableNumber ?: 0,
        locationName = locationName ?: "",
        date = date ?: "",
        timeFrom = timeFrom ?: "",
        items = items?.map { it.toModel() } ?: emptyList(),
        orderStatus = orderStatus ?: "")
}