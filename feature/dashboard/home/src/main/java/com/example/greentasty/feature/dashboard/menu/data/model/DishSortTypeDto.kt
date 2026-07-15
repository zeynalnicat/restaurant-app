package com.example.greentasty.feature.dashboard.menu.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class DishSortTypeDto(val value: String) {
    @SerialName("popularity,desc")
    POPULARITY_DESCENDING("popularity,desc"),

    @SerialName("popularity,asc")
    POPULARITY_ASCENDING("popularity,asc"),

    @SerialName("price,desc")
    PRICE_DESCENDING("price,desc"),

    @SerialName("price,asc")
    PRICE_ASCENDING("price,asc")
}
