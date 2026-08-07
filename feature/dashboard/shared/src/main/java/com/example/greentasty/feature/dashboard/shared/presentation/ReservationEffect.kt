package com.example.greentasty.feature.dashboard.shared.presentation

sealed interface ReservationEffect {

    data object RemoveReservations: ReservationEffect
}