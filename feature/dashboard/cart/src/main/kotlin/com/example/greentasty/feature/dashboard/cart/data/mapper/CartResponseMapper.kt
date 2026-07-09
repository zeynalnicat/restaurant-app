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
    val orders = content?.map { it.toModel() } ?: emptyList()
    
    return CartModel(
        draftOrders = orders.filter { it.status == OrderStatus.DRAFT },
        submittedOrders = orders.filter { it.status == OrderStatus.SUBMITTED },
    )
}


fun OrdersResponseModel.toModel(): OrderModel {
    val items = dishItems?.map { it.toModel() } ?: emptyList()
    val totalPrice = items.sumOf { it.price * it.quantity }

    return OrderModel(
        id = id ?: "",
        reservationId = reservationId ?: "",
        locationName = "",
        address = address ?: "",
        date = date?.let {
            DateTimeUtils.formatToDisplayDate(date)
        } ?: "",
        time = timeSlot ?: "",
        tableNumber = 0,
        status = when (state) {
            "DRAFT" -> OrderStatus.DRAFT
            "SUBMITTED" -> OrderStatus.SUBMITTED
            else -> OrderStatus.UNKNOWN
        },
        items = items,
        totalPrice = totalPrice,
        locationId = ""
    )
}

fun OrderDishResponseModel.toModel(): CartDishModel {
    return CartDishModel(
        id = dishId ?: "",
        dishId = dishId ?: "",
        name = dishName ?: "",
        imageUrl = dishImageUrl ?: "",
        price = dishPrice?.toDoubleOrNull() ?: 0.0,
        weight = 0.0, // Not provided in new response
        quantity = dishQuantity ?: 0,
        status = null,
        expectedReadyTime = ""
    )
}