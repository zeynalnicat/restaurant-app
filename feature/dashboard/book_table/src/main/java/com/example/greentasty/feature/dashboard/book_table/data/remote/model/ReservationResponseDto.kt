package com.example.greentasty.feature.dashboard.book_table.data.remote.model

import com.example.greentasty.core.common.util.DateTimeUtils
import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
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
) {
    fun toModel() = ConfirmedReservationModel(
        reservationId = reservationId,
        locationName = locationName,
        locationAddress = locationName,
        date = DateTimeUtils.formatToDisplayDate(date),
        timeFrom = timeFrom,
        timeTo = timeTo,
        guests = guests,
        tableNumber = tableNumber,
        status = status
    )
}
