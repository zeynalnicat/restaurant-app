package com.example.greentasty.feature.dashboard.shared.data.mapper

import com.example.greentasty.feature.dashboard.shared.data.model.LocationResponseModel
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel


fun LocationResponseModel.toModel(): LocationModel {
    return LocationModel(
        id = id ?: "",
        address = address?: "",
        name = name?: "",
        description = description?: "",
        totalCapacity = totalCapacity?: 0,
        averageOccupancy = averageOccupancy?: 0.0,
        rating = rating ?: 0.0,
        imageUrl = imageUrl ?: ""
    )

}