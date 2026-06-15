package com.example.greentasty.feature.dashboard.book_table.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.book_table.domain.LocationModel
import com.example.greentasty.feature.dashboard.book_table.domain.TableModel

sealed interface BookTableContract {

    sealed interface Intent : UiIntent {
        data class LocationChanged(val location: LocationModel) : Intent
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val time: String) : Intent
        data class GuestsChanged(val count: Int) : Intent
        data object FindTable : Intent
    }

    sealed interface Effect : UiEffect {
        data object NavigateToConfirmation : Effect
    }

    data class State(
        val locations: List<LocationModel> = emptyList(),
        val selectedLocation: LocationModel? = null,
        val selectedDate: String = "",
        val selectedTime: String = "",
        val availableTimeSlots: List<String> = emptyList(),
        val guestCount: Int = 2,
        val tables: List<TableModel> = emptyList(),
        val isSearchPerformed: Boolean = false
    ) : UiState {
        val isFindTableEnabled: Boolean
            get() = selectedDate.isNotEmpty() && selectedTime.isNotEmpty()
    }
}