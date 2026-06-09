package com.example.greentasty.feature.dashboard.shared.data.mapper

import com.example.greentasty.feature.dashboard.shared.data.model.LocationResponseModel
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel


fun LocationResponseModel.toModel(): LocationModel {
    return LocationModel(
        id = id,
        address = address,
        name = name,
        description = description,
        totalCapacity = totalCapacity,
        averageOccupancy = averageOccupancy,
        rating = rating,
        imageUrl = imageUrl
    )

}