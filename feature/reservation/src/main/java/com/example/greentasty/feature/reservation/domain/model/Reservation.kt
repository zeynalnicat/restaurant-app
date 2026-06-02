package com.example.greentasty.feature.reservation.domain.model

data class Reservation(
    val id: String,
    val restaurantName: String,
    val date: String,
    val time: String,
    val guests: Int
)
