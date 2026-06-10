package com.example.greentasty.feature.dashboard.book_table.presentation

import com.example.greentasty.core.common.BaseViewModel
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class BookTableViewModel : BaseViewModel<BookTableContract.State, BookTableContract.Intent, BookTableContract.Effect>(
    BookTableContract.State(
        locations = listOf("48 Rustaveli Avenue", "14 Baratashvili Street", "9 Abashidze Street"),
        selectedLocation = "48 Rustaveli Avenue",
        selectedDate = "Mar 14, 2028",
        selectedTime = "12:15 p.m.",
        guestCount = 4
    )
) {

    override suspend fun handleIntent(intent: BookTableContract.Intent) {
        when (intent) {
            is BookTableContract.Intent.LocationChanged -> {
                setState { copy(selectedLocation = intent.location) }
            }
            is BookTableContract.Intent.DateChanged -> {
                setState { copy(selectedDate = intent.date) }
            }
            is BookTableContract.Intent.TimeChanged -> {
                setState { copy(selectedTime = intent.time) }
            }
            is BookTableContract.Intent.GuestsChanged -> {
                setState { copy(guestCount = intent.count) }
            }
            BookTableContract.Intent.FindTable -> {
                // TODO: Implement reservation search
                sendEffect(BookTableContract.Effect.NavigateToConfirmation)
            }
        }
    }
}