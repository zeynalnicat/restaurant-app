package com.example.greentasty.feature.dashboard.shared.domain

data class MenuDishModel(
    val id: String,
    val name: String,
    val imageUrl: String,
    val price: Double,
    val weight: Double,
    val locationId:String,
    val category: String = "",
    val state: DishState,
    val quantity: Int = 0,
) {

    companion object {
        val mock = MenuDishModel(
            id = "",
            name = "kebab",
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSaN3Vr4oso27fl0dvAjDwn3rTgv1QEOA0v3g&s",
            price = 12.0,
            weight = 200.0,
            locationId = "123123",
            state = DishState.ACTIVE
        )
    }
}


enum class DishState(val title:String){
    ON_STOP("On Stop"),
    ACTIVE("Active")
}
