package com.example.greentasty.feature.dashboard.book_table.data

import kotlinx.serialization.Serializable

@Serializable
data class MakeReservationRequest(
    val tableId: String,
    val timeSlotId: String,
    val locationId: String?,
    val date: String,
    val guests: Int
)
