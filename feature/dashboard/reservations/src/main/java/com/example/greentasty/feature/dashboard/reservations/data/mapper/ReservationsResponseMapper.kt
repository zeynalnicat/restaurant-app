package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.AnonymousFeedbackQrResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.AvailableActions
import com.example.greentasty.feature.dashboard.reservations.data.model.Status
import com.example.greentasty.feature.dashboard.reservations.data.model.UserReservationsResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterReservationDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.AnonymousFeedbackQrModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationActions
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationStatus
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract


fun UserReservationsResponseModel.toModel(): UserReservationModel {
    return UserReservationModel(
        reservationId = this.reservationId.orEmpty(),
        locationName = this.locationName.orEmpty(),
        date = this.date.orEmpty(),
        timeFrom = this.timeFrom.orEmpty(),
        timeTo = this.timeTo.orEmpty(),
        guests = this.guests ?: 0,
        tableNumber = this.tableNumber ?: 0,
        status = this.status?.toDomain() ?: ReservationStatus.RESERVED,
        availableActions = this.availableActions?.map { it.toDomain() } ?: emptyList(),
        canPreOrder = this.canPreOrder ?: false,
        hasPreOrder = this.hasPreOrder ?: false,
        locationId = this.locationId.orEmpty()
    )
}

fun WaiterReservationDto.toModel(): WaiterReservationModel {
    return WaiterReservationModel(
        reservationId = this.reservationId.orEmpty(),
        locationAddress = this.locationAddress.orEmpty(),
        date = this.date.orEmpty(),
        timeSlot = this.timeSlot?.toModel() ?: TimeSlotModel("", "", ""),
        preOrdersCount = this.preOrdersCount ?: 0,
        hasPreOrders = this.hasPreOrders ?: false,
        clientId = this.clientId,
        clientName = this.clientName,
        clientSurname = this.clientSurname,
        clientRole = this.clientRole,
        guestType = this.guestType,
        visitorNumber = this.visitorNumber,
        guestsCount = this.guestsCount ?: 0,
        tableNumber = this.tableNumber ?: 0,
        status = this.status?.toStatusDomain() ?: ReservationStatus.UNKNOWN,
        availableActions = this.availableActions?.map { it.toActionsDomain() } ?: emptyList(),
        locationId = this.locationId.orEmpty(),
    )
}


fun String.toStatusDomain(): ReservationStatus {
    return try {
        ReservationStatus.valueOf(this.uppercase())
    } catch (e: Exception) {
        ReservationStatus.UNKNOWN
    }
}

fun String.toActionsDomain(): ReservationActions {
    return when (this.uppercase()) {
        "CANCEL" -> ReservationActions.CANCEL
        "EDIT" -> ReservationActions.EDIT
        "LEAVE_FEEDBACK" -> ReservationActions.LEAVE_FEEDBACK
        "UPDATE_FEEDBACK" -> ReservationActions.UPDATE_FEEDBACK
        "PRE_ORDER" -> ReservationActions.PRE_ORDER
        "CREATE_ORDER" -> ReservationActions.CREATE_ORDER
        "EDIT_ORDER" -> ReservationActions.EDIT_ORDER
        "ANONYMOUS_FEEDBACK" -> ReservationActions.ANONYMOUS_FEEDBACK
        else -> ReservationActions.EDIT
    }
}


fun Status.toDomain(): ReservationStatus {
    return when (this) {
        Status.RESERVED -> ReservationStatus.RESERVED
        Status.CANCELLED -> ReservationStatus.CANCELLED
        Status.COMPLETED -> ReservationStatus.COMPLETED
        Status.IN_PROGRESS -> ReservationStatus.IN_PROGRESS
        Status.FINISHED -> ReservationStatus.FINISHED
    }
}

fun AvailableActions.toDomain(): ReservationActions {
    return when (this) {
        AvailableActions.CANCEL -> ReservationActions.CANCEL
        AvailableActions.EDIT -> ReservationActions.EDIT
        AvailableActions.LEAVE_FEEDBACK -> ReservationActions.LEAVE_FEEDBACK
        AvailableActions.UPDATE_FEEDBACK -> ReservationActions.UPDATE_FEEDBACK
        AvailableActions.PRE_ORDER -> ReservationActions.PRE_ORDER
        AvailableActions.EDIT_PRE_ORDER -> ReservationActions.EDIT_PRE_ORDER
        AvailableActions.EDIT_ORDER -> ReservationActions.EDIT_ORDER
        AvailableActions.CREATE_ORDER -> ReservationActions.CREATE_ORDER

    }
}

fun WaiterReservationModel.toCloseOrderDetails() = ReservationsContract.CloseOrderDetails(
    tableNumber = tableNumber.toString(),
    customerName = displayName ?: "",
    guestsCount = guestsCount,
    timeSlot = displayDate
)

fun AnonymousFeedbackQrResponseDto.toModel(): AnonymousFeedbackQrModel {
    return AnonymousFeedbackQrModel(
        reservationId = this.reservationId.orEmpty(),
        feedbackUrl = this.feedbackUrl.orEmpty()
    )
}
