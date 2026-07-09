package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel
import com.example.greentasty.uikit.foundation.constants.DefaultPreview

@Composable
fun ReservationModal(
    table: TableModel?,
    guestCount: Int,
    endTime: String,
    selectedSlot: TimeSlotModel?,
    confirmedReservation: ConfirmedReservationModel?,
    onClose: () -> Unit,
    onGuestsChanged: (Int) -> Unit,
    onSlotChanged: (TimeSlotModel) -> Unit,
    onMakeReservation: () -> Unit,
    onCancel: (String)->Unit,
    onEdit: (String) -> Unit,
    editReservationId:String,
    modifier: Modifier = Modifier,
) {
    AnimatedContent(
        targetState = confirmedReservation,
        transitionSpec = {
            if (targetState != null) {
                (slideInHorizontally { width -> width } + fadeIn()).togetherWith(
                    slideOutHorizontally { width -> -width } + fadeOut())
            } else {
                (slideInHorizontally { width -> -width } + fadeIn()).togetherWith(
                    slideOutHorizontally { width -> width } + fadeOut())
            }
        },
        label = "ReservationModalContentTransition"
    ) { confirmed ->
        if (confirmed != null && editReservationId.isEmpty()) {
            ReservationConfirmedContent(
                reservation = confirmed,
                onClose = onClose,
                modifier = modifier,
                onCancel = onCancel,
                onEdit = onEdit
            )
        } else if (table != null) {
            MakeReservationContent(
                table = table,
                guestCount = guestCount,
                endTime = endTime,
                selectedSlot = selectedSlot,
                onClose = onClose,
                onGuestsChanged = onGuestsChanged,
                onSlotChanged = onSlotChanged,
                onMakeReservation = onMakeReservation,
                modifier = modifier,
                editReservationId = editReservationId

            )
        }
    }
}

@DefaultPreview
@Composable
fun ReservationModalPreview() {
    val mockSlot = TimeSlotModel("1", "12:15 p.m.", "1:45 p.m.")
    ReservationModal(
        table = TableModel(
            tableId = "1",
            tableNumber = 1,
            capacity = 4,
            locationAddress = "48 Rustaveli Avenue",
            imageUrl = "",
            date = "March 14, 2026",
            availableSlots = listOf(mockSlot)
        ),
        guestCount = 4,
        endTime = "1:45 p.m.",
        selectedSlot = mockSlot,
        confirmedReservation = null,
        onClose = {},
        onGuestsChanged = {},
        onSlotChanged = {},
        onMakeReservation = {},
        onCancel = {},
        onEdit = {},
        editReservationId =""
    )
}

@DefaultPreview
@Composable
fun ReservationModalConfirmedPreview() {
    ReservationModal(
        table = null,
        guestCount = 4,
        endTime = "1:45 p.m.",
        selectedSlot = null,
        confirmedReservation = ConfirmedReservationModel(
            reservationId = "1",
            locationName = "Green & Tasty",
            locationAddress = "48 Rustaveli Avenue",
            date = "Oct 14, 2024",
            timeFrom = "12:15 p.m.",
            timeTo = "1:45 p.m.",
            guests = 4,
            tableNumber = 1,
            status = "Confirmed"
        ),
        onClose = {},
        onGuestsChanged = {},
        onSlotChanged = {},
        onMakeReservation = {},
        onCancel = {},
        onEdit = {},
        editReservationId = ""
    )
}
