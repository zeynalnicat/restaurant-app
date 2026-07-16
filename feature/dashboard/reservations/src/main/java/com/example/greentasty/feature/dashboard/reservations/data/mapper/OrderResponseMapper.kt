package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.DishSearchResponseModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel


fun DishSearchResponseModel.toModel(): OrderDishModel {
    return OrderDishModel(
        dishId = dishId ?: "",
        name = name ?: "",
        description = description ?: "",
        imageUrl = imageUrl ?: "",
        quantity = 1,
        price = price ?: 0.0
    )
}
