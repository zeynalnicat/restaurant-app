package com.example.greentasty.feature.dashboard.reservations.presentation

import UiEffect
import UiIntent
import UiState

sealed interface ReservationsContract {

    sealed interface Intent: UiIntent

    sealed interface Effect: UiEffect

    data class State(
        val isLoading: Boolean = false
    ):UiState
}