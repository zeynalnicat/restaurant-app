package com.example.greentasty.feature.dashboard.reservations.domain.model

data class ReservationOrderModel(
    val orderId: String,
    val dishId: String,
    val customerName: String,
    val tableNumber: Int,
    val locationName: String,
    val date: String,
    val timeFrom: String,
    val orderStatus: String,
    val items: List<OrderDishModel>

)