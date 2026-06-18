package com.example.greentasty.feature.dashboard.cart.domain.model

data class CartDishModel(
    val id:String,
    val name:String,
    val price:Double,
    val quantity: Int,
    val readyTime: Int,
    val imageUrl: String,

){

    companion object {
        val empty = CartDishModel(
            id = "",
            name = "",
            price = 0.0,
            quantity = 0,
            readyTime = 0,
            imageUrl = ""
        )

        val mock = CartDishModel(
            id = "1",
            name = "Pizza",
            price = 10.0,
            quantity = 2,
            readyTime = 30,
            imageUrl = "https://media.istockphoto.com/id/501266025/photo/seekh-kabab-5.jpg?s=612x612&w=0&k=20&c=D6JXEtB4OLF9A91nAfDYLlh507LlbmP_M9PZBoJqD9Q="
        )
    }
}
