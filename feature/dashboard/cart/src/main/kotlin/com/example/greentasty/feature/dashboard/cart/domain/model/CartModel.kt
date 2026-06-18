package com.example.greentasty.feature.dashboard.cart.domain.model

data class CartModel(
    val orderNumber: Int,
    val dishes: List<CartDishModel>,
    val totalPayment : Double ,
    val locationAddress: String,
    val date: String ,
    val tableNumber: Int,
    val timeFrom: String,
    val timeTo:String,

){

    companion object {
        val mock = CartModel(
            orderNumber = 1,
            dishes = listOf(CartDishModel.mock,CartDishModel.mock),
            totalPayment = 10.0,
            locationAddress = "Location Address",
            date = "Date",
            tableNumber = 1,
            timeFrom = "Time From",
            timeTo = "Time To",
        )
    }
}