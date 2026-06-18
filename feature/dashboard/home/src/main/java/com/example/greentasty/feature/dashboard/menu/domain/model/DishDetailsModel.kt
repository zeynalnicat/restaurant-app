package com.example.greentasty.feature.dashboard.menu.domain.model

data class DishDetailsModel(
    val id:String,
    val name:String,
    val ingredients: String,
    val imageUri:String,
    val calories: Double,
    val protein: Double,
    val fat: Double,
    val carbs: Double,
    val price: Double,
    val quantity: Double
){

    companion object {
        val empty = DishDetailsModel(
            id = "",
            name = "",
            ingredients = "",
            imageUri = "",
            calories = 0.0,
            protein = 0.0,
            fat = 0.0,
            carbs = 0.0,
            price = 0.0,
            quantity = 0.0
        )

        val mock = DishDetailsModel(
            id = "1",
            name = "Pizza",
            ingredients = "Tomato, Cheese, Mozzarella",
            imageUri = "https://media.istockphoto.com/id/501266025/photo/seekh-kabab-5.jpg?s=612x612&w=0&k=20&c=D6JXEtB4OLF9A91nAfDYLlh507LlbmP_M9PZBoJqD9Q=",
            calories = 200.0,
            protein = 20.0,
            fat = 10.0,
            carbs = 50.0,
            price = 10.0,
            quantity = 1.0
        )

    }
}
