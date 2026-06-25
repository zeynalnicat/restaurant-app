package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationsModel


sealed interface ReservationsContract {

    sealed interface Intent : UiIntent {
        data object GetReservations : Intent
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val time: String) : Intent
    }

    sealed interface Effect : UiEffect

    data class State(
        val reservations: List<UserReservationsModel> = emptyList(),
        val selectedDate: String = "",
        val selectedTime: String = "",
        val availableTimeSlots: List<TimeSlotModel> = emptyList(),
        val availableTimesDisplay: List<String> = emptyList(), // to show in UI
        val waiterName: String = "",
        val showWaiterGreeting: Boolean = false,
        val showFilters: Boolean = false,
        val showManagementBar: Boolean = false,
    ) : UiState
}