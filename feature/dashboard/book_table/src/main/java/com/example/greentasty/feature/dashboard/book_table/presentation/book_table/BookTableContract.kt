package com.example.greentasty.feature.dashboard.book_table.presentation.book_table

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.LocationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel

sealed interface BookTableContract {

    sealed interface Intent : UiIntent {
        data class LocationChanged(val location: LocationModel) : Intent
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val time: String) : Intent
        data class GuestsChanged(val count: Int) : Intent
        data object FindTable : Intent

        data class SelectSlot(val table: TableModel, val slot: TimeSlotModel) : Intent
        data object CloseReservationModal : Intent

        data class CancelReservation(val reservationId: String) : Intent
        data class ReservationGuestsChanged(val count: Int) : Intent
        data class ReservationSlotChanged(val slot: TimeSlotModel) : Intent
        data object MakeReservation : Intent

        data class EditReservation(val reservationId:String) : Intent
    }

    sealed interface Effect : UiEffect {
        data object NavigateToConfirmation : Effect
    }

    data class State(
        val isLoading: Boolean = false,
        val locations: List<LocationModel> = emptyList(),
        val selectedLocation: LocationModel? = null,
        val selectedDate: String = "",
        val selectedTime: String = "",
        val availableTimeSlots: List<String> = emptyList(),
        val guestCount: Int = 2,
        val tables: List<TableModel> = emptyList(),
        val isSearchPerformed: Boolean = false,

        val selectedTable: TableModel? = null,
        val selectedSlot: TimeSlotModel? = null,
        val reservationGuestCount: Int = 2,
        val reservationStartTime: String = "",
        val reservationEndTime: String = "",
        val isReservationModalVisible: Boolean = false,
        val confirmedReservation: ConfirmedReservationModel? = null,
        val editedReservationId: String = ""
    ) : UiState {
        val isFindTableEnabled: Boolean
            get() = selectedDate.isNotEmpty() && selectedTime.isNotEmpty()
    }
}