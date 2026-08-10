package com.example.greentasty.core.database.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reservations")
data class ReservationEntity(
    @PrimaryKey
    val id: String,
    val timeFrom: String,
    val timeTo: String,
    val guests: Int,
    val tableNumber: Int,
    val status: String,
    val locationName: String,
    val date:String,
    val clientName: String="",
    val clientSurname:String= "",
    val guestType: String = "",
)