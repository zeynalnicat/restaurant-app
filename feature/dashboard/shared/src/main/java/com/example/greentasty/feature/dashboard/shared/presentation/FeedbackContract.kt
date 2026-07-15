package com.example.greentasty.feature.dashboard.shared.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel

sealed interface FeedbackContract {

    sealed interface Intent : UiIntent {
        data class FeedbackTypeChanged(val type: FeedbackType) : Intent
        data class FeedbackCommentChanged(val comment: String, val aboutServiceQuality: Boolean) : Intent
        data class RateQuality(val rating: Double, val aboutServiceQuality: Boolean) : Intent
        
        data class ReservationSelected(val reservationId: String) : Intent
        data class GetReservationFeedback(val reservationId: String) : Intent
        
        data class AnonymousFeedbackReceived(val reservationId: String, val token: String) : Intent
        
        data object SubmitFeedback : Intent
        data object UpdateFeedback : Intent
        data object ClearFeedback : Intent

        data class AcceptSuggestion(val suggestion: String, val aboutServiceQuality: Boolean) : Intent
        data object DismissSuggestion : Intent
    }

    sealed interface Effect : UiEffect {
        data object FeedbackSubmitted : Effect
    }

    data class State(
        val reservationId: String = "",
        val token: String? = null,
        val waiterDetails: WaiterDetailsModel = WaiterDetailsModel.EMPTY,
        val serviceComment: String = "",
        val cuisineComment: String = "",
        val serviceRating: Double = 2.0,
        val cuisineRating: Double = 2.0,
        val selectedFeedbackTab: FeedbackType = FeedbackType.SERVICE_QUALITY,
        val isUpdateMode: Boolean = false,
        val isLoading: Boolean = false,
        val isAnonymous: Boolean = false,
        val suggestions: List<String> = emptyList()
    ) : UiState
}
