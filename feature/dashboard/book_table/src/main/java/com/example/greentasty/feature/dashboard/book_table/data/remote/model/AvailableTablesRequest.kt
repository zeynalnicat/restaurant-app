package com.example.greentasty.feature.dashboard.book_table.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AvailableTablesRequest(
    @SerialName("locationId")
    val locationId: String? = null,
    @SerialName("date")
    val date: String, // YYYY-MM-DD
    @SerialName("time")
    val time: String, // HH:mm
    @SerialName("guests")
    val guests: Int? = null
)