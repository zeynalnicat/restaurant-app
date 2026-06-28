package com.example.greentasty.feature.dashboard.reservations.presentation

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetAvailableTimesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationsUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetTablesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@KoinViewModel
class ReservationsViewModel(
    private val getReservationsUseCase: GetReservationsUseCase,
    private val getAvailableTimesUseCase: GetAvailableTimesUseCase,
    private val getTablesUseCase: GetTablesUseCase,
    private val reservationsRepository: ReservationsRepository,
    private val sessionManager: SessionManager
) :
    BaseViewModel<ReservationsContract.State, ReservationsContract.Intent, ReservationsContract.Effect>(
        ReservationsContract.State(
            selectedDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
        )
    ) {

    init {
        observeRole()
        viewModelScope.launch { getReservations() }
        getAvailableTimes()
        getTables()
    }

    override suspend fun handleIntent(intent: ReservationsContract.Intent) {
        when (intent) {
            is ReservationsContract.Intent.DateChanged -> {
                val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val formattedDate = formatter.format(Date(intent.date))

                setState { copy(selectedDate = formattedDate) }
            }

            is ReservationsContract.Intent.TimeChanged -> {
                setState {
                    copy(
                        selectedTimeSlot = if (selectedTimeSlot?.id == intent.slot?.id) null else intent.slot
                    )
                }
            }

            is ReservationsContract.Intent.TableChanged -> {
                setState {
                    copy(selectedTable = if (selectedTable?.id == intent.table?.id) null else intent.table)
                }
            }

            is ReservationsContract.Intent.SearchReservations -> {
                viewModelScope.launch { getReservations() }
            }
        }
    }

    private suspend fun getReservations() {
        showLoading()
        val role = sessionManager.session.first().role

        if (role == AuthenticationRole.WAITER) fetchWaiterReservations()
        else fetchUserReservations()

        hideLoading()
    }

    private suspend fun fetchWaiterReservations() {
        reservationsRepository.getWaiterReservations(
            date = currentState.selectedDate,
            timeSlotId = currentState.selectedTimeSlot?.id,
            tableId = currentState.selectedTable?.id
        ).onSuccess { waiterList ->
            setState {
                copy(
                    lastSearchedDate = selectedDate,
                    lastSearchedTimeSlotId = selectedTimeSlot?.id,
                    reservations = waiterList.map { ReservationsContract.ReservationListItem.Waiter(it) },
                    hasLoadedReservations = true
                )
            }
        }.onFailure {
            setState { copy(hasLoadedReservations = true) }
            it.printStackTrace()
        }
    }

    private suspend fun fetchUserReservations() {
        getReservationsUseCase(Unit).onSuccess { userList ->
            setState {
                copy(
                    reservations = userList.map { ReservationsContract.ReservationListItem.User(it) },
                    hasLoadedReservations = true
                )
            }
        }.onFailure {
            setState { copy(hasLoadedReservations = true) }
            it.printStackTrace()
        }
    }

    private fun getAvailableTimes() {
        viewModelScope.launch {
            getAvailableTimesUseCase(Unit).onSuccess { times ->
                setState {
                    copy(availableTimeSlots = times)
                }
            }.onFailure {
                it.printStackTrace()
            }
        }
    }

    private fun getTables() {
        viewModelScope.launch {
            val locationId = sessionManager.session
                .map { it.waiterLocationId }
                .first { it.isNotBlank() }   // wait until we have a real location

            getTablesUseCase(locationId)
                .onSuccess { tables -> setState { copy(availableTables = tables) } }
                .onFailure { it.printStackTrace() }
        }
    }

    private fun observeRole() {
        viewModelScope.launch {
            sessionManager.session.collect { session ->
                val isStaff = session.role == AuthenticationRole.WAITER

                setState {
                    copy(
                        waiterName = session.waiterUsername,
                        showWaiterVariant = isStaff
                    )
                }
            }
        }
    }
}
