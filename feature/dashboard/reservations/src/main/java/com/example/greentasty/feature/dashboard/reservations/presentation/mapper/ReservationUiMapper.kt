package com.example.greentasty.feature.dashboard.reservations.presentation.mapper

import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.presentation.model.ReservationCardUiModel

fun UserReservationModel.toCardUiModel() = ReservationCardUiModel(
    reservationId = reservationId,
    tableNumber = tableNumber,
    status = status,
    locationName = locationName,
    displayDate = displayDate,
    timeFrom = timeFrom,
    timeTo = timeTo,
    guests = guests,
    availableActions = availableActions,
    locationId = locationId,
    canCloseOrder = false
)

fun WaiterReservationModel.toCardUiModel() = ReservationCardUiModel(
    reservationId = reservationId,
    tableNumber = tableNumber,
    status = status,
    locationName = locationAddress,
    locationId = locationId,
    displayDate = displayDate,
    timeFrom = timeSlot.from,
    timeTo = timeSlot.to,
    guests = guestsCount,
    availableActions = availableActions,
    guestTypeLabel = guestTypeLabel,
    displayName = displayName,
    hasPreOrders = hasPreOrders,
    preOrdersCount = preOrdersCount,
    canCloseOrder = false
)