package com.example.greentasty.feature.dashboard.location.data.mapper

import com.example.greentasty.feature.dashboard.location.data.model.LocationDetailResponseModel
import com.example.greentasty.feature.dashboard.location.domain.model.LocationDetailModel


fun LocationDetailResponseModel.toModel(): LocationDetailModel {

    return LocationDetailModel(
        id = id ?: "",
        address = address ?: "",
        name = name ?: "",
        restaurantName = restaurantName ?: "",
        description = description ?: "",
        overallRating = overallRating ?: 0.0,
        imageUrl = imageUrl ?: ""

    )
}