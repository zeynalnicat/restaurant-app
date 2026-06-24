package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel


sealed interface ReservationsContract {

    sealed interface Intent: UiIntent {
        data object GetReservations: Intent
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val time: String) : Intent
    }

    sealed interface Effect: UiEffect

    data class State(
        val reservations: List<ReservationsModel> = emptyList(),
        val selectedDate: String = "",
        val selectedTime: String = "",
        val availableTimeSlots: List<String> = emptyList(),
        val waiterName: String = "",
        val showWaiterGreeting: Boolean = false,
        val showFilters: Boolean = false,
        val showManagementBar: Boolean = false,
    ): UiState
}