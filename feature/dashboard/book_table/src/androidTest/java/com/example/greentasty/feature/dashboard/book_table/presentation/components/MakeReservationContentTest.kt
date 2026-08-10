package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class MakeReservationContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — reserve button is shown in its initial (non-edit) state
    @Test
    fun reserveButton_isDisplayed_whenNotEditing() {
        setContent(editReservationId = "")

        composeTestRule
            .onNodeWithTag("reserveButton")
            .assertIsDisplayed()
    }

    // 2 — reserve button is shown in edit mode
    @Test
    fun reserveButton_isDisplayed_whenEditing() {
        setContent(editReservationId = "reservation-123")

        composeTestRule
            .onNodeWithTag("reserveButton")
            .assertIsDisplayed()
    }

    // 3 — tapping the CTA fires onMakeReservation
    @Test
    fun onMakeReservation_isCalled_whenReserveButtonClicked() {
        var called = false

        setContent(onMakeReservation = { called = true })

        composeTestRule
            .onNodeWithTag("reserveButton")
            .performClick()

        assertTrue(called)
    }

    // 4 — tapping the close (×) icon fires onClose
    @Test
    fun onClose_isCalled_whenCloseButtonClicked() {
        var called = false

        setContent(onClose = { called = true })

        composeTestRule
            .onNodeWithTag("closeModalButton")
            .performClick()

        assertTrue(called)
    }

    // 5 — the close icon and reserve button are both displayed in the default state
    @Test
    fun closeButton_and_reserveButton_areBothDisplayed() {
        setContent()

        composeTestRule.onNodeWithTag("closeModalButton").assertIsDisplayed()
        composeTestRule.onNodeWithTag("reserveButton").assertIsDisplayed()
    }

    // — helpers —

    private fun setContent(
        editReservationId: String = "",
        onClose: () -> Unit = {},
        onMakeReservation: () -> Unit = {}
    ) {
        composeTestRule.setContent {
            MakeReservationContent(
                table = sampleTable(),
                guestCount = 2,
                endTime = "1:45 p.m.",
                selectedSlot = sampleSlot(),
                onClose = onClose,
                onGuestsChanged = {},
                onSlotChanged = {},
                onMakeReservation = onMakeReservation,
                editReservationId = editReservationId
            )
        }
    }

    private fun sampleSlot() = TimeSlotModel(
        timeSlotId = "s1",
        from = "12:15 p.m.",
        to = "1:45 p.m."
    )

    private fun sampleTable() = TableModel(
        tableId = "1",
        tableNumber = 3,
        capacity = 4,
        locationAddress = "43 Rustaveli Avenue",
        imageUrl = "",
        date = "Mar 14, 2028",
        availableSlots = listOf(sampleSlot())
    )
}
