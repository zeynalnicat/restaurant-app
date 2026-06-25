package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationsModel


sealed interface ReservationsContract {

    sealed interface Intent : UiIntent {
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val slot: TimeSlotModel?) : Intent
        data class TableChanged(val table: TableModel?) : Intent
    }

    sealed interface Effect : UiEffect

    data class State(
        val reservations: List<UserReservationsModel> = emptyList(),
        val selectedDate: String = "",
        val availableTimeSlots: List<TimeSlotModel> = emptyList(),
        val selectedTimeSlot: TimeSlotModel? = null,
        val availableTables: List<TableModel> = emptyList(),
        val selectedTable: TableModel? = null,
        val waiterName: String = "",
        val showWaiterVariant: Boolean = false,
        val hasLoadedReservations: Boolean = false,
    ) : UiState
}
