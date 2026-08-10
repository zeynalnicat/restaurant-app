package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class ReservationConfirmedContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — both action buttons are visible on the confirmed screen
    @Test
    fun editAndCancelButtons_areDisplayed() {
        setContent()

        composeTestRule.onNodeWithTag("editReservationButton").assertIsDisplayed()
        composeTestRule.onNodeWithTag("cancelReservationButton").assertIsDisplayed()
    }

    // 2 — tapping Edit passes the correct reservation id to the callback
    @Test
    fun onEdit_isCalled_withCorrectId_whenEditButtonClicked() {
        var editedId = ""
        val reservation = sampleReservation(id = "res-42")

        setContent(reservation = reservation, onEdit = { editedId = it })

        composeTestRule
            .onNodeWithTag("editReservationButton")
            .performClick()

        assertEquals("res-42", editedId)
    }

    // 3 — tapping Cancel passes the correct reservation id to the callback
    @Test
    fun onCancel_isCalled_withCorrectId_whenCancelButtonClicked() {
        var cancelledId = ""
        val reservation = sampleReservation(id = "res-99")

        setContent(reservation = reservation, onCancel = { cancelledId = it })

        composeTestRule
            .onNodeWithTag("cancelReservationButton")
            .performClick()

        assertEquals("res-99", cancelledId)
    }

    // 4 — the location address from the reservation is visible on screen
    @Test
    fun locationAddress_isDisplayed() {
        setContent(reservation = sampleReservation())

        composeTestRule
            .onNodeWithText("48 Rustaveli Avenue")
            .assertIsDisplayed()
    }

    // — helpers —

    private fun setContent(
        reservation: ConfirmedReservationModel = sampleReservation(),
        onEdit: (String) -> Unit = {},
        onCancel: (String) -> Unit = {}
    ) {
        composeTestRule.setContent {
            ReservationConfirmedContent(
                reservation = reservation,
                onClose = {},
                onCancel = onCancel,
                onEdit = onEdit
            )
        }
    }

    private fun sampleReservation(id: String = "res-1") = ConfirmedReservationModel(
        reservationId = id,
        locationName = "Green & Tasty",
        locationAddress = "48 Rustaveli Avenue",
        date = "Mar 14, 2028",
        timeFrom = "12:15 p.m.",
        timeTo = "1:45 p.m.",
        guests = 2,
        tableNumber = 3,
        status = "Confirmed"
    )
}
