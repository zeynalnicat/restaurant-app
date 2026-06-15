package com.example.greentasty.feature.dashboard.book_table.data.mapper

import com.example.greentasty.feature.dashboard.book_table.data.remote.model.LocationDto
import com.example.greentasty.feature.dashboard.book_table.domain.model.LocationModel

fun LocationDto.toModel(): LocationModel {
    return LocationModel(
        id = id,
        name = name
    )
}