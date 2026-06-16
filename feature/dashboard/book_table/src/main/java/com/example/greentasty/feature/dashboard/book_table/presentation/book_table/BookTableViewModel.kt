package com.example.greentasty.feature.dashboard.book_table.presentation.book_table

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.FetchRestaurantLocationsUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.MakeReservationUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.SearchAvailableTablesUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@KoinViewModel
class BookTableViewModel(
    private val fetchLocationsUseCase: FetchRestaurantLocationsUseCase,
    private val searchTablesUseCase: SearchAvailableTablesUseCase,
    private val makeReservationUseCase: MakeReservationUseCase,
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
                val slots = generateTimeSlots(formattedDate)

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
                val location = currentState.locations.find { it.name == intent.table.locationAddress }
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
                        selectedSlot = null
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
        }
    }

    private suspend fun makeReservation() {
        val selectedTable = currentState.selectedTable ?: return
        val selectedSlot = currentState.selectedSlot ?: return
        val selectedLocation = currentState.selectedLocation ?: return

        showLoading()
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
        hideLoading()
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
        val slots = generateTimeSlots(currentState.selectedDate)
        setState { copy(availableTimeSlots = slots) }
    }

    private fun generateTimeSlots(selectedDate: String): List<String> {
        val times = mutableListOf<String>()
        val formatter = SimpleDateFormat("h:mm a", Locale.US)
        val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val isToday = selectedDate.isEmpty() || selectedDate == todayStr

        val calendar = Calendar.getInstance().apply {
            if (isToday) {
                // Show times after current time with proper 30-minute intervals
                val minutes = get(Calendar.MINUTE)
                if (minutes < 30) {
                    set(Calendar.MINUTE, 30)
                } else {
                    add(Calendar.HOUR_OF_DAY, 1)
                    set(Calendar.MINUTE, 0)
                }
            } else {
                // Show all timeslots while restaurant is open (Assuming 9:00 AM - 12:00 AM)
                set(Calendar.HOUR_OF_DAY, 9)
                set(Calendar.MINUTE, 0)
            }
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        // Restaurant closes at 12:00 AM, last reservation at 11:00 PM
        val endCalendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        if (calendar.after(endCalendar)) return emptyList()

        while (calendar.before(endCalendar) || (calendar == endCalendar)) {
            times.add(formatter.format(calendar.time))
            calendar.add(Calendar.MINUTE, 30)
        }
        return times
    }
}