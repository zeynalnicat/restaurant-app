package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel


sealed interface ReservationsContract {

    sealed interface Intent: UiIntent {
        data object GetReservations: Intent
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val time: String) : Intent

        data class FeedbackTypeChanged(val type: FeedbackType) : Intent

        data class FeedbackCommentChanged(val comment: String) : Intent

        data class ReservationSelected(val reservationId: String) : Intent

        data class ClearSelectedReservation(val reservationId: String) : Intent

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
        val reservationFeedbackDetail: FeedbackModel = FeedbackModel.EMPTY,
        val comment: String = "",
        val selectedReservationId: String = "",
        val selectedFeedbackTab: FeedbackType = FeedbackType.SERVICE_QUALITY,
    ): UiState
}