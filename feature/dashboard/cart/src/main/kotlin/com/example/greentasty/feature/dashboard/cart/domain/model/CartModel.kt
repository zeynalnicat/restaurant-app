package com.example.greentasty.feature.dashboard.cart.domain.model

data class CartModel(
    val draftOrders: List<OrderModel>,
    val submittedOrders: List<OrderModel>,

    ) {

    companion object {
        val EMPTY = CartModel(
            draftOrders = emptyList(),
            submittedOrders = emptyList(),
        )

    }
}