package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationFeedbackUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationWaiterDetailsUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationsUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.SubmitFeedbackUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.UpdateReservationFeedbackUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@KoinViewModel
class ReservationsViewModel(
    private val getReservationsUseCase: GetReservationsUseCase,
    private val getFeedbackDetailsUseCase: GetReservationWaiterDetailsUseCase,
    private val submitFeedbackUseCase: SubmitFeedbackUseCase,
    private val getReservationFeedbackUseCase: GetReservationFeedbackUseCase,
    private val updateReservationFeedbackUseCase: UpdateReservationFeedbackUseCase,
    private val sessionManager: SessionManager,
) :
    BaseViewModel<ReservationsContract.State, ReservationsContract.Intent, ReservationsContract.Effect>(
        ReservationsContract.State()
    ) {

    init {
        observeRole()
    }

    override suspend fun handleIntent(intent: ReservationsContract.Intent) {
        when (intent) {
            ReservationsContract.Intent.GetReservations -> getReservations()
            is ReservationsContract.Intent.DateChanged -> {
                val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val formattedDate = formatter.format(Date(intent.date))

                setState { copy(selectedDate = formattedDate) }
            }

            is ReservationsContract.Intent.TimeChanged -> {
                setState { copy(selectedTime = intent.time) }
            }

            is ReservationsContract.Intent.FeedbackTypeChanged -> {
                setState { copy(selectedFeedbackTab = intent.type) }
            }

            is ReservationsContract.Intent.FeedbackCommentChanged -> {
                setState { copy(comment = intent.comment) }
            }

            is ReservationsContract.Intent.ReservationSelected -> {
                setState { copy(selectedReservationId = intent.reservationId) }
                getFeedbackWaiterDetails()
            }

            is ReservationsContract.Intent.ClearSelectedReservation -> {
                setState {
                    copy(
                        selectedReservationId = "",
                        comment = "",
                        selectedFeedbackTab = FeedbackType.SERVICE_QUALITY,
                        updateFeedback = false,
                    )
                }
            }

            is ReservationsContract.Intent.SubmitFeedback -> {
                submitFeedback(intent.rating)
            }

            is ReservationsContract.Intent.GetReservationFeedback -> {
                setState {
                    copy(
                        selectedReservationId = intent.reservationId,
                        updateFeedback = true
                    )
                }
                getReservationFeedback()
            }

            is ReservationsContract.Intent.UpdateFeedback -> {
                updateFeedback(intent.rating)
            }
        }
    }


    private suspend fun getReservations() {
        showLoading()
        setState { copy(isLoading = true) }
        getReservationsUseCase(Unit).onSuccess {
            setState {
                copy(
                    reservations = it,
                    isLoading = false
                )
            }
        }.onFailure {
            it.printStackTrace()
            setState { copy(isLoading = false) }
        }
        hideLoading()
    }

    private fun observeRole() {
        viewModelScope.launch {
            sessionManager.session.collect { session ->
                val isStaff = session.role == AuthenticationRole.WAITER

                setState {
                    copy(
                        waiterName = session.waiterUsername,
                        showWaiterGreeting = isStaff,
                        showFilters = isStaff,
                        showManagementBar = isStaff
                    )
                }
            }
        }
    }

    private suspend fun getFeedbackWaiterDetails() {
        showLoading()
        getFeedbackDetailsUseCase(params = GetReservationWaiterDetailsUseCase.Params(currentState.selectedReservationId)).onSuccess {
            setState {
                copy(
                    reservationWaiterDetail = it
                )
            }
        }
        hideLoading()
    }

    private suspend fun submitFeedback(rating: Double) {
        showLoading()
        submitFeedbackUseCase(
            params = SubmitFeedbackUseCase.Params(
                currentState.selectedReservationId,
                currentState.selectedFeedbackTab,
                currentState.comment,
                rating
            )
        ).onSuccess {
            setState {
                copy(
                    selectedReservationId = "",
                    comment = "",
                    selectedFeedbackTab = FeedbackType.SERVICE_QUALITY,
                    updateFeedback = false
                )


            }
            showSuccess(UiText.StringResource(Strings.reservation_submit_feedback_success))
        }
            .onFailure {
                showError(it.message ?: AppErrors.UNKNOWN_ERROR)
            }

        hideLoading()
    }

    private suspend fun getReservationFeedback() {
        showLoading()
        getReservationFeedbackUseCase(params = GetReservationFeedbackUseCase.Params(currentState.selectedReservationId)).onSuccess {
            setState {
                copy(
                    reservationWaiterDetail = it.waiterDetails,
                    comment = it.comment,
                    selectedFeedbackTab = it.type
                )
            }
        }
        hideLoading()
    }

    private suspend fun updateFeedback(rating: Double) {
        showLoading()
        updateReservationFeedbackUseCase(
            params = UpdateReservationFeedbackUseCase.Params(
                currentState.selectedReservationId,
                currentState.selectedFeedbackTab,
                currentState.comment,
                rating
            )

        ).onSuccess {
            showSuccess(UiText.StringResource(Strings.reservation_update_feedback_success))
            setState {
                copy(
                    selectedReservationId = "",
                    comment = "",
                    selectedFeedbackTab = FeedbackType.SERVICE_QUALITY,
                    updateFeedback = false
                )
            }

        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()

    }


}