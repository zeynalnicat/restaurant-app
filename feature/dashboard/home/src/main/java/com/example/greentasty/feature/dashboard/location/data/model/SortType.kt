package com.example.greentasty.feature.dashboard.location.data.model

import kotlinx.serialization.Serializable


@Serializable
enum class SortType(val value:String) {
    OLDEST_FIRST("date,asc"),
    NEWEST_FIRST("date,desc"),
    TOP_RATED_FIRST("rate,desc"),
    LOW_RATED_FIRST("rate,asc")
}