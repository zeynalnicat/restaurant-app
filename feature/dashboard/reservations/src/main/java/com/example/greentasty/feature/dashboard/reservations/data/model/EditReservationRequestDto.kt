package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.Serializable

@Serializable
data class EditReservationRequestDto (
    val timeSlotId:String,
    val date:String,
    val guests:Int
)
