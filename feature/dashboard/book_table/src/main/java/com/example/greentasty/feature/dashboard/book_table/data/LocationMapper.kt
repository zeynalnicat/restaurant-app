package com.example.greentasty.feature.dashboard.book_table.data

import com.example.greentasty.feature.dashboard.book_table.domain.LocationModel

fun LocationDto.toModel(): LocationModel {
    return LocationModel(
        id = id,
        name = name
    )
}