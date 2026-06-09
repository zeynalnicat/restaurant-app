package com.example.greentasty.feature.dashboard.shared.data.mapper

import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel


fun DishResponseModel.toModel(): MenuDishModel{
    return MenuDishModel(
        id = id,
        name = name,
        price = price,
        weight = weight,
        imageUrl = imageUrl,
        locationId = locationId
    )

}