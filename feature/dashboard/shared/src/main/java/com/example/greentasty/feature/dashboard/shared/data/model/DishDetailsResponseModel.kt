package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class DishDetailsResponseModel(

    @SerialName("dishId")
    val dishId: String?=null,
    @SerialName("name")
    val name: String?=null,
    @SerialName("price")
    val price: Double?=null,
    @SerialName("weight")
    val weight: Double?=null,
    @SerialName("imageUrl")
    val imageUrl: String?=null,
    @SerialName("category")
    val category: String?=null,
    @SerialName("state")
    val state: String?=null,
    @SerialName("ingredients")
    val ingredients: List<String>?=null,
    @SerialName("nutritionalFacts")
    val nutritionalFacts: NutritionalFactsResponseModel?=null

)
{
}

@Serializable
data class NutritionalFactsResponseModel(
    @SerialName("calories")
    val calories: String?=null,
    @SerialName("protein")
    val protein: String?=null,
    @SerialName("fats")
    val fats: String?=null,
    @SerialName("carbohydrates")
    val carbohydrates: String?=null,
    @SerialName("vitaminsAndMinerals")
    val vitaminsAndMinerals: String?=null
)