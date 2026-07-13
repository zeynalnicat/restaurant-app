package com.example.greentasty.feature.dashboard.book_table.presentation.book_table

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.core.common.util.TimeUtils
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.CancelReservationUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.EditReservationUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.FetchRestaurantLocationsUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.MakeReservationUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.SearchAvailableTablesUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@KoinViewModel
class BookTableViewModel(
    private val fetchLocationsUseCase: FetchRestaurantLocationsUseCase,
    private val searchTablesUseCase: SearchAvailableTablesUseCase,
    private val makeReservationUseCase: MakeReservationUseCase,
    private val cancelReservationUseCase: CancelReservationUseCase,
    private val editReservationUseCase: EditReservationUseCase,
) : BaseViewModel<BookTableContract.State, BookTableContract.Intent, BookTableContract.Effect>(
    BookTableContract.State()
) {

    init {
        updateAvailableTimeSlots()
        viewModelScope.launch { fetchRestaurantLocations() }
    }

    override suspend fun handleIntent(intent: BookTableContract.Intent) {
        when (intent) {
            is BookTableContract.Intent.LocationChanged -> {
                val newLocation =
                    if (currentState.selectedLocation?.id == intent.location.id) null else intent.location
                setState { copy(selectedLocation = newLocation, isSearchPerformed = false) }
            }

            is BookTableContract.Intent.DateChanged -> {
                val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val formattedDate = formatter.format(Date(intent.date))
                val slots = TimeUtils.generateTimeSlots(formattedDate)

                setState {
                    // Check if the current time exists in the newly generated slots
                    val isTimeStillAvailable = slots.contains(selectedTime)
                    copy(
                        selectedDate = formattedDate,
                        availableTimeSlots = slots,
                        selectedTime = if (isTimeStillAvailable) selectedTime else "",
                        isSearchPerformed = false
                    )
                }
            }

            is BookTableContract.Intent.TimeChanged -> {
                setState { copy(selectedTime = intent.time, isSearchPerformed = false) }
            }

            is BookTableContract.Intent.GuestsChanged -> {
                setState { copy(guestCount = intent.count, isSearchPerformed = false) }
            }

            BookTableContract.Intent.FindTable -> {
                searchAvailableTables()
            }

            is BookTableContract.Intent.SelectSlot -> {
                val location =
                    currentState.locations.find { it.name == intent.table.locationAddress }
                setState {
                    copy(
                        selectedTable = intent.table,
                        selectedSlot = intent.slot,
                        selectedLocation = location ?: selectedLocation,
                        reservationGuestCount = guestCount,
                        reservationStartTime = intent.slot.from,
                        reservationEndTime = intent.slot.to,
                        isReservationModalVisible = true
                    )
                }
            }

            BookTableContract.Intent.CloseReservationModal -> {
                val wasConfirmed = currentState.confirmedReservation != null
                setState {
                    copy(
                        isReservationModalVisible = false,
                        confirmedReservation = null,
                        selectedTable = null,
                        selectedSlot = null,
                        editedReservationId = ""
                    )
                }
                if (wasConfirmed) {
                    viewModelScope.launch { searchAvailableTables() }
                }
            }

            is BookTableContract.Intent.ReservationGuestsChanged -> {
                setState { copy(reservationGuestCount = intent.count) }
            }

            is BookTableContract.Intent.ReservationSlotChanged -> {
                setState {
                    copy(
                        reservationStartTime = intent.slot.from,
                        reservationEndTime = intent.slot.to,
                        selectedSlot = intent.slot
                    )
                }
            }

            BookTableContract.Intent.MakeReservation -> {
                viewModelScope.launch { makeReservation() }
            }

            is BookTableContract.Intent.CancelReservation -> {
                cancelReservation(intent.reservationId)
            }

            is BookTableContract.Intent.EditReservation -> {
                setState { copy(editedReservationId = intent.reservationId) }
            }
        }
    }

    private suspend fun makeReservation() {
        val selectedTable = currentState.selectedTable ?: return
        val selectedSlot = currentState.selectedSlot ?: return
        val selectedLocation = currentState.selectedLocation ?: return

        showLoading()

        if (currentState.editedReservationId.isNotEmpty()) {
            editReservation()
        } else {
            val result = makeReservationUseCase(
                MakeReservationUseCase.Params(
                    tableId = selectedTable.tableId,
                    timeSlotId = selectedSlot.timeSlotId,
                    locationId = selectedLocation.id,
                    date = currentState.selectedDate,
                    guests = currentState.reservationGuestCount
                )
            )

            result.fold(
                onSuccess = {
                    setState { copy(confirmedReservation = it) }
                }
            ) {
                // TODO: Handle error
            }
        }

        hideLoading()
    }

    private suspend fun editReservation() {
        val result = editReservationUseCase(
            EditReservationUseCase.Params(
                reservationId = currentState.editedReservationId,
                timeSlotId = currentState.selectedSlot!!.timeSlotId,
                date = currentState.selectedDate,
                guests = currentState.reservationGuestCount
            )
        )
        result.fold(
            onSuccess = {
                setState { copy(confirmedReservation = it, editedReservationId = "") }
            }
        ) {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
    }

    private suspend fun searchAvailableTables() {
        showLoading()
        val result = searchTablesUseCase(
            SearchAvailableTablesUseCase.Params(
                locationId = currentState.selectedLocation?.id,
                date = currentState.selectedDate,
                time = currentState.selectedTime,
                guests = currentState.guestCount
            )
        )

        result.fold(
            onSuccess = { setState { copy(tables = it, isSearchPerformed = true) } },
            onFailure = { setState { copy(isSearchPerformed = true) } }
        )
        hideLoading()
    }

    private suspend fun fetchRestaurantLocations() {
        fetchLocationsUseCase(Unit)
            .onSuccess {
                setState { copy(locations = it) }
            }.onFailure {
                // TODO: errors will be handled globally soon...
            }
    }

    private fun updateAvailableTimeSlots() {
        val slots = TimeUtils.generateTimeSlots(currentState.selectedDate)
        setState { copy(availableTimeSlots = slots) }
    }

    private suspend fun cancelReservation(reservationId: String) {
        showLoading()
        cancelReservationUseCase(CancelReservationUseCase.Params(reservationId)).onSuccess {
            setState { copy(confirmedReservation = null, isReservationModalVisible = false) }
            showSuccess(UiText.StringResource(Strings.reservation_success_cancel))
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }
}
