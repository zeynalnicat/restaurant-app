package com.example.greentasty.feature.dashboard.cart.domain.model

data class CartDishModel(
    val id: String,
    val dishId: String,
    val name: String,
    val imageUrl: String,
    val price: Double,
    val weight: Double,
    val quantity: Int,
    val status: String?,
    val expectedReadyTime: String

) {
    companion object {
        val mock = CartDishModel(
            id = "1",
            dishId = "plov",
            name = "Plov",
            imageUrl = "",
            weight = 400.0,
            expectedReadyTime = "15",
            quantity = 4,
            price = 100.0,
            status = null
        )

        val empty = CartDishModel(
            id = "",
            dishId = "",
            name = "",
            imageUrl = "",
            weight = 0.0,
            expectedReadyTime = "",
            quantity = 0,
            price = 0.0,
            status = null
        )

    }

}