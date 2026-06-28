package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.core.common.util.DateTimeUtils
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel


sealed interface ReservationsContract {

    sealed interface Intent : UiIntent {
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val slot: TimeSlotModel?) : Intent
        data class TableChanged(val table: TableModel?) : Intent
        data object SearchReservations : Intent
    }

    sealed interface Effect : UiEffect

    sealed interface ReservationListItem {
        val timeFrom: String
        val displayDate: String

        data class User(val data: UserReservationModel) : ReservationListItem {
            override val timeFrom: String get() = data.timeFrom
            override val displayDate: String get() = data.displayDate
        }

        data class Waiter(val data: WaiterReservationModel) : ReservationListItem {
            override val timeFrom: String get() = data.timeSlot.from
            override val displayDate: String get() = data.displayDate
        }
    }

    data class State(
        val reservations: List<ReservationListItem> = emptyList(),
        val selectedDate: String = "",
        val availableTimeSlots: List<TimeSlotModel> = emptyList(),
        val selectedTimeSlot: TimeSlotModel? = null,
        val availableTables: List<TableModel> = emptyList(),
        val selectedTable: TableModel? = null,
        val waiterName: String = "",
        val showWaiterVariant: Boolean = false,
        val hasLoadedReservations: Boolean = false,
        val lastSearchedDate: String = "",
        val lastSearchedTimeSlotId: String? = null,
    ) : UiState {

        val activeDisplayDate: String get() = DateTimeUtils.formatToDisplayDate(selectedDate)
        val selectedDisplayDate: String get() = DateTimeUtils.formatToDisplayDate(lastSearchedDate.ifEmpty { selectedDate })
        val showReservationSummary: Boolean get() = reservations.isNotEmpty()
    }
}