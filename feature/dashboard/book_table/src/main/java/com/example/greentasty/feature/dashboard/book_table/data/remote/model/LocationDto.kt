package com.example.greentasty.feature.dashboard.book_table.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocationDto(
    @SerialName("id")
    val id: String,
    @SerialName("address")
    val name: String
)
