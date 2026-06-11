package com.example.greentasty.feature.dashboard.book_table.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface BookTableContract {

    sealed interface Intent : UiIntent {
        data class LocationChanged(val location: String) : Intent
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val time: String) : Intent
        data class GuestsChanged(val count: Int) : Intent
        data object FindTable : Intent
    }

    sealed interface Effect : UiEffect {
        data object NavigateToConfirmation : Effect
    }

    data class State(
        val isLoading: Boolean = false,
        val locations: List<String> = emptyList(),
        val selectedLocation: String = "",
        val selectedDate: String = "",
        val selectedTime: String = "",
        val availableTimeSlots: List<String> = emptyList(),
        val guestCount: Int = 2,
        val isLocationDropdownExpanded: Boolean = false
    ) : UiState
}