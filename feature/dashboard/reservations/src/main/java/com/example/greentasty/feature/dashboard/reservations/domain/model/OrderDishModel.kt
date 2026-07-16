package com.example.greentasty.feature.dashboard.reservations.domain.model

data class OrderDishModel(
    val id: String,
    val dishId: String,
    val name: String,
    val imageUrl: String,
    val price: Double,
    val quantity: Int,

    ) {
    companion object {
        val mock = OrderDishModel(
            id = "1",
            dishId = "plov",
            name = "Plov",
            imageUrl = "",
            quantity = 4,
            price = 100.0,
        )

        val empty = OrderDishModel(
            id = "",
            dishId = "",
            name = "",
            imageUrl = "",

            quantity = 0,
            price = 0.0,

            )

    }

}