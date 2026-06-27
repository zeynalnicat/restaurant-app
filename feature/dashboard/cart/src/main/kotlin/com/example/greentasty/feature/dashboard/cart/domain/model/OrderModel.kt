package com.example.greentasty.feature.dashboard.cart.domain.model

data class OrderModel(
    val id: String,
    val reservationId: String,
    val locationName: String,
    val address: String,
    val date: String,
    val time: String,
    val tableNumber: Int,
    val status: OrderStatus,
    val items: List<CartDishModel>,
    val totalPrice: Double
)
