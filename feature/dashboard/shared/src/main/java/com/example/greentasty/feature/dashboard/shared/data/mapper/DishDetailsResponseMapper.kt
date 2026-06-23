package com.example.greentasty.feature.dashboard.shared.data.mapper

import com.example.greentasty.feature.dashboard.shared.data.model.DishDetailsResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.NutritionalFactsResponseModel
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.NutritionalFactsModel


fun DishDetailsResponseModel.toModel(): DishDetailsModel{
    return DishDetailsModel(
        id = dishId ?: "",
        name = name ?: "",
        price = price ?: 0.0,
        weight = weight ?: 0.0,
        imageUrl = imageUrl ?: "",
        category = category ?: "",
        state = state ?: "",
        ingredients = ingredients ?: emptyList(),
        nutritionalFacts = nutritionalFacts?.toModel() ?: NutritionalFactsModel.empty
    )



}


fun NutritionalFactsResponseModel.toModel(): NutritionalFactsModel {

    return NutritionalFactsModel(
        calories = calories ?: "",
        protein = protein ?: "",
        fat = fats ?: "",
        carbs = carbohydrates ?: "",
        vitamins = vitaminsAndMinerals ?: ""
    )
}
