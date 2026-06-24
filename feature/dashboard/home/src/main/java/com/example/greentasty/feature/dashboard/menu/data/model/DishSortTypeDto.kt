package com.example.greentasty.feature.dashboard.menu.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class DishSortTypeDto {
    POPULARITY_DESCENDING,
    POPULARITY_ASCENDING,
    PRICE_DESCENDING,
    PRICE_ASCENDING,
}

