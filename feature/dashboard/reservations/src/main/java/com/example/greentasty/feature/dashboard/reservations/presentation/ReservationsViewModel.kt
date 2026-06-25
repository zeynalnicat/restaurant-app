package com.example.greentasty.feature.dashboard.reservations.presentation

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetAvailableTimesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationsUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@KoinViewModel
class ReservationsViewModel(
    private val getReservationsUseCase: GetReservationsUseCase,
    private val getAvailableTimesUseCase: GetAvailableTimesUseCase,
    private val sessionManager: SessionManager
) :
    BaseViewModel<ReservationsContract.State, ReservationsContract.Intent, ReservationsContract.Effect>(
        ReservationsContract.State(
            selectedDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
            selectedTime = SimpleDateFormat("h:mm a", Locale.US).format(Date())
        )
    ) {

    init {
        observeRole()
        getAvailableTimes()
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

    private fun getAvailableTimes() {
        viewModelScope.launch {
            getAvailableTimesUseCase(Unit).onSuccess { times ->
                setState {
                    copy(
                        availableTimeSlots = times,
                        availableTimesDisplay = times.map { it.from }
                    )
                }
            }.onFailure {
                it.printStackTrace()
            }
        }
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
