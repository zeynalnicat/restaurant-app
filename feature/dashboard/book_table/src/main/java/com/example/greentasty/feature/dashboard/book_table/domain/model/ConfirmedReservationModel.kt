package com.example.greentasty.feature.dashboard.book_table.domain.model

data class ConfirmedReservationModel(
    val reservationId: String,
    val locationName: String,
    val locationAddress: String,
    val date: String,
    val timeFrom: String,
    val timeTo: String,
    val guests: Int,
    val tableNumber: Int,
    val status: String
)
