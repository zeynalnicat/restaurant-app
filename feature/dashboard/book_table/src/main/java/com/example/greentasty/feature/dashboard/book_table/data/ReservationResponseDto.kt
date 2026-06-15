package com.example.greentasty.feature.dashboard.book_table.data

import kotlinx.serialization.Serializable

@Serializable
data class ReservationResponseDto(
    val reservationId: String,
    val locationName: String,
    val date: String,
    val timeFrom: String,
    val timeTo: String,
    val guests: Int,
    val tableNumber: Int,
    val status: String
)
