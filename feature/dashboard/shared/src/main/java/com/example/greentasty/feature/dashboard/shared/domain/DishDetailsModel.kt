package com.example.greentasty.feature.dashboard.shared.domain

data class DishDetailsModel(
     val id: String,
     val name: String,
     val price: Double,
     val weight: Double,
     val imageUrl: String,
     val category: String,
     val state: String,
     val ingredients: List<String>,
     val nutritionalFacts: NutritionalFactsModel,

){

    companion object {
        val mock = DishDetailsModel(
            id = "1",
            name = "Pizza",
            price = 10.0,
            weight = 500.0,
            imageUrl = "https://www.google.com/images/branding/googlelogo/2x/googlelogo_color_272x9",
            category = "Pizza",
            state = "Available",
            ingredients = listOf("Tomato", "Cheese", "Dough"),
            nutritionalFacts = NutritionalFactsModel(
                calories = "100",
                protein = "10",
                fat = "10",
                carbs = "10",
                vitamins = "10"
            ),
        )

        val empty = DishDetailsModel(
            id = "",
            name = "",
            price = 0.0,
            weight = 0.0,
            imageUrl = "",
            category = "",
            state = "",
            ingredients = emptyList(),
            nutritionalFacts = NutritionalFactsModel.empty)

    }
}


data class NutritionalFactsModel(
    val calories: String,
    val protein: String,
    val fat: String,
    val carbs: String,
    val vitamins: String
){
    companion object {
        val empty = NutritionalFactsModel(
            calories = "",
            protein = "",
            fat = "",
            carbs = "",
            vitamins = ""
        )
    }
}
