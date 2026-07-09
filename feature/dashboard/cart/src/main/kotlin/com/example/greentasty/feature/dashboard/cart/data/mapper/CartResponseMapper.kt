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

    return CartModel(
        draftOrders = notSubmitted?.map { it.toModel() } ?: emptyList(),
        submittedOrders = submitted?.map { it.toModel() } ?: emptyList(),
    )
}


fun OrdersResponseModel.toModel(): OrderModel {
    return OrderModel(
        id = preOrderId ?: "",
        reservationId = reservationId ?: "",
        locationName = locationName ?: "",
        address = address ?: "",
        date = date?.let {
            DateTimeUtils.formatToDisplayDate(date)
        } ?: "",
        time = timeFrom ?: "",
        tableNumber = tableNumber ?: 0,
        status = when (preOrderStatus) {
            "DRAFT" -> OrderStatus.DRAFT
            "SUBMITTED" -> OrderStatus.SUBMITTED
            else -> OrderStatus.UNKNOWN
        },
        items = items?.map { it.toModel() } ?: emptyList(),
        totalPrice = totalPrice ?: 0.0,
        locationId = locationId ?: ""
    )
}

fun OrderDishResponseModel.toModel(): CartDishModel {
    return CartDishModel(
        id = itemId ?: "",
        dishId = dishId ?: "",
        name = dishName ?: "",
        imageUrl = imageUrl ?: "",
        price = price ?: 0.0,
        weight = weight ?: 0.0,
        quantity = quantity ?: 0,
        status = itemStatus,
        expectedReadyTime = expectedReadyTime ?: ""
    )
}