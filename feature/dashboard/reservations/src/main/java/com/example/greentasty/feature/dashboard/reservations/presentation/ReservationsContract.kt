package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel


sealed interface ReservationsContract {

    sealed interface Intent: UiIntent {
        data object GetReservations: Intent
    }

    sealed interface Effect: UiEffect

    data class State(
        val reservations: List<ReservationsModel> = emptyList()
    ): UiState
}