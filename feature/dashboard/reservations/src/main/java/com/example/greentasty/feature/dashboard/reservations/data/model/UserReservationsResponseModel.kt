package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserReservationsResponseModel(

    @SerialName("id")
    val reservationId: String?=null,
    @SerialName("locationId")
    val locationId: String?=null,
    @SerialName("locationAddress")
    val locationName: String?=null,
    @SerialName("date")
    val date: String?=null,
    @SerialName("timeFrom")
    val timeFrom: String?=null,
    @SerialName("timeTo")
    val timeTo: String?=null,
    @SerialName("timeSlot")
    val timeSlot: String?=null,
    @SerialName("guestsNumber")
    val guests: Int?=null,
    @SerialName("tableNumber")
    val tableNumber: Int?=null,
    @SerialName("status")
    val status: Status?=null,
    @SerialName("availableActions")
    val availableActions: List<AvailableActions>?=null,
    @SerialName("canPreOrder")
    val canPreOrder: Boolean?=null,
    @SerialName("hasPreOrder")
    val hasPreOrder: Boolean?=null,
)

@Serializable
enum class Status{
    RESERVED,
    CANCELLED,
    COMPLETED,
    IN_PROGRESS,
    FINISHED,
}

@Serializable

enum class AvailableActions{
    CANCEL,
    EDIT,
    LEAVE_FEEDBACK,
    UPDATE_FEEDBACK,
    PRE_ORDER,
    EDIT_PRE_ORDER,
    EDIT_ORDER,
    CREATE_ORDER
}


