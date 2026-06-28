package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.AvailableActions
import com.example.greentasty.feature.dashboard.reservations.data.model.ReservationsResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.model.Status
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationActions
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationStatus
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel


fun ReservationsResponseModel.toModel(): ReservationsModel {
    return ReservationsModel(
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