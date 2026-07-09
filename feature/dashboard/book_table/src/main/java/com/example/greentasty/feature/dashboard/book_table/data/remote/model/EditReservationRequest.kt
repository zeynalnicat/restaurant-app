package com.example.greentasty.feature.dashboard.book_table.data.remote.model

import kotlinx.serialization.Serializable


@Serializable
data class EditReservationRequest(
    val timeSlotId:String,
    val date:String,
    val guests:Int
)
