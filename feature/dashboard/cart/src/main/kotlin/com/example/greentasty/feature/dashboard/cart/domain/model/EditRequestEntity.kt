package com.example.greentasty.feature.dashboard.cart.domain.model

data class Order(
    val items: List<OrderItem>
)

data class OrderItem(
    val dishId: String,
    val quantity: Int
)