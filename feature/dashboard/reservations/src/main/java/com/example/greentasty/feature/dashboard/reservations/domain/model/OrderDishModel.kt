package com.example.greentasty.feature.dashboard.reservations.domain.model

data class OrderDishModel(
    val dishId: String,
    val name: String,
    val description: String,
    val imageUrl: String,
    val price: Double,
    val quantity: Int,

    ) {
    companion object {
        val mock = OrderDishModel(
            dishId = "plov",
            name = "Plov",
            imageUrl = "",
            description = "Plov description",
            quantity = 4,
            price = 100.0,
        )

        val empty = OrderDishModel(
            dishId = "",
            name = "",
            imageUrl = "",
            description = "",
            quantity = 0,
            price = 0.0,

            )

    }

}