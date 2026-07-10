package com.example.greentasty.feature.dashboard.cart.data.mapper

import com.example.greentasty.core.common.util.DateTimeUtils
import com.example.greentasty.feature.dashboard.cart.data.model.CartResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.OrderDishResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.OrdersResponseModel
import com.example.greentasty.feature.dashboard.cart.domain.model.CartDishModel
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderStatus


fun CartResponseModel.toModel(): CartModel {
    val notSubmitted = notSubmitted ?: emptyList()
    val submitted = submitted ?: emptyList()
    
    return CartModel(
        draftOrders = notSubmitted.map { it.toModel() },
        submittedOrders = submitted.map { it.toModel() },
    )
}


fun OrdersResponseModel.toModel(): OrderModel {
    val items = dishItems?.map { it.toModel() } ?: emptyList()
    val totalPrice = items.sumOf { it.price * it.quantity }

    return OrderModel(
        id = id ?: "",
        reservationId = reservationId ?: "",
        locationName = locationName ?: "",
        address = address ?: "",
        date = date?.let {
            DateTimeUtils.formatToDisplayDate(date)
        } ?: "",
        time = timeFrom ?: "",
        tableNumber = tableNumber ?: 0,
        status = when (state) {
            "DRAFT" -> OrderStatus.DRAFT
            "SUBMITTED" -> OrderStatus.SUBMITTED
            else -> OrderStatus.UNKNOWN
        },
        items = items ?: emptyList(),
        totalPrice = totalPrice,
        locationId = locationId ?: "",
    )
}

fun OrderDishResponseModel.toModel(): CartDishModel {
    return CartDishModel(
        id = itemId ?: "",
        dishId = dishId ?: "",
        name = dishName ?: "",
        imageUrl = dishImageUrl ?: "",
        price = dishPrice?.toDoubleOrNull() ?: 0.0,
        weight = weight ?: 0.0,
        quantity = dishQuantity ?: 0,
        status = status ?: "",
        expectedReadyTime = expectedReadyTime ?: "",

    )
}