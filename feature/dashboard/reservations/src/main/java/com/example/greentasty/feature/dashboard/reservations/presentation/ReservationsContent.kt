package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationsModel
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationFilters
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationList
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationManagementBar
import com.example.greentasty.feature.dashboard.reservations.presentation.components.WaiterGreetingBox
import com.example.greentasty.uikit.components.base.BaseDatePicker
import com.example.greentasty.uikit.components.base.BaseOptionPicker
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReservationsContent(
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit,
    navigateBookTable: () -> Unit,
) {

    var showDatePicker by remember { mutableStateOf(value = false) }
    var showTimePicker by remember { mutableStateOf(value = false) }
    var showTablePicker by remember { mutableStateOf(value = false) }

    LaunchedEffect(Unit) {
        postIntent(ReservationsContract.Intent.GetReservations)
    }

    if (showDatePicker) {
        BaseDatePicker(
            selectedDate = state.selectedDate,
            onDateSelected = { millis ->
                millis?.let {
                    postIntent(ReservationsContract.Intent.DateChanged(it))
                }
            },
            onDismiss = { showDatePicker = false },
        )
    }

    if (showTimePicker) {
        BaseOptionPicker(
            title = stringResource(Strings.reservation_select_time_title),
            subtitle = stringResource(Strings.reservation_time_interval_subtitle),
            icon = ImageVector.vectorResource(Drawables.icon_clock),
            items = state.availableTimeSlots,
            selectedItem = state.availableTimeSlots.find { it.from == state.selectedTime },
            itemLabel = { it.from },
            onItemSelect = { slot ->
                postIntent(ReservationsContract.Intent.TimeChanged(slot.from))
            },
            onDismiss = { showTimePicker = false }
        )
    }

    if (showTablePicker) {
        val anyTableLabel = stringResource(Strings.reservation_any_table)
        val allTables = remember(state.availableTables) {
            listOf(TableModel.any) + state.availableTables
        }
        
        BaseOptionPicker(
            title = stringResource(Strings.reservation_select_table_title),
            subtitle = stringResource(Strings.reservation_select_table_subtitle),
            icon = ImageVector.vectorResource(Drawables.icon_table),
            items = allTables,
            selectedItem = state.selectedTable ?: TableModel.any,
            itemLabel = { 
                if (it.id.isEmpty()) anyTableLabel 
                else stringResource(Strings.reservation_table_label, it.tableNumber, it.capacity)
            },
            onItemSelect = { table ->
                postIntent(ReservationsContract.Intent.TableChanged(table))
            },
            onDismiss = { showTablePicker = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = BaseTheme.dimens.dp16)
    ) {
        // Header
        Spacer(Modifier.height(BaseTheme.dimens.dp24))
        BaseText(
            text = stringResource(Strings.reservations_title),
            style = BaseTheme.style.s32Medium,
        )

        // Waiter Greeting!
        if (state.showWaiterGreeting) {
            Spacer(Modifier.height(BaseTheme.dimens.dp20))
            WaiterGreetingBox(
                title = "Hello, ${state.waiterName}",
                role = stringResource(Strings.reservation_waiter_role)
            )
        }

        // Filters
        if (state.showFilters) {
            Spacer(Modifier.height(BaseTheme.dimens.dp16))
            ReservationFilters(
                selectedDate = state.selectedDate,
                selectedTime = state.selectedTime,
                selectedTable = if ((state.selectedTable == null) || state.selectedTable.id.isEmpty()) {
                    stringResource(Strings.reservation_any_table)
                } else {
                    stringResource(Strings.reservation_table_filter_label, state.selectedTable.tableNumber)
                },
                onDateClick = { showDatePicker = true },
                onTimeClick = { showTimePicker = true },
                onTableClick = { showTablePicker = true }
            ) {
                // search click here
            }
        }

        // Summary Row
        if (state.showManagementBar) {
            Spacer(Modifier.height(BaseTheme.dimens.dp16))
            ReservationManagementBar(
                reservationCount = state.reservations.size,
            ) { }
        }

        // Reservation content
        Spacer(Modifier.height(BaseTheme.dimens.dp4))
        ReservationList(
            modifier = Modifier.weight(1f),
            reservations = state.reservations,
            onNoContentAction = navigateBookTable
        )
    }
}

@DefaultPreview
@Composable
fun ReservationsContentPreview() {
    ReservationsContent(
        state = ReservationsContract.State(
            reservations = List(3) { UserReservationsModel.mock.copy(reservationId = it.toString()) },
            availableTimeSlots = List(5) { TimeSlotModel(it.toString(), "${9+it}:00 AM", "${10+it}:00 AM") },
        ),
        postIntent = {}
    ) { }
}

// empty state
@DefaultPreview
@Composable
fun ReservationsEmptyContentPreview() {
    ReservationsContent(
        state = ReservationsContract.State(),
        postIntent = {}
    ) { }
}
