package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationsUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@KoinViewModel
class ReservationsViewModel(
    private val getReservationsUseCase: GetReservationsUseCase,
    private val sessionManager: SessionManager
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
            }

            is ReservationsContract.Intent.ClearSelectedReservation -> {
                setState { copy(selectedReservationId = "") }
            }
        }
    }


    private suspend fun getReservations() {
        showLoading()
        getReservationsUseCase(Unit).onSuccess {
            setState {
                copy(
                    reservations = it
                )
            }
        }.onFailure {
            it.printStackTrace()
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

}