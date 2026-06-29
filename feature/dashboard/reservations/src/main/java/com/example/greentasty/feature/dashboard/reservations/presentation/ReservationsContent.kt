package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.presentation.components.GiveFeedbackBottomSheet
import com.example.greentasty.feature.dashboard.reservations.presentation.components.NewReservationBottomSheet
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationFilters
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationList
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationManagementBar
import com.example.greentasty.feature.dashboard.reservations.presentation.components.WaiterGreetingBox
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import com.example.greentasty.uikit.components.base.BaseDatePicker
import com.example.greentasty.uikit.components.base.BaseOptionPicker
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.DatePickerDefaults
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReservationsContent(
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit,
    navigateBookTable: () -> Unit,
    navigateMenu: (String, String) -> Unit,
) {

    var showDatePicker by remember { mutableStateOf(value = false) }
    var showTimePicker by remember { mutableStateOf(value = false) }
    var showTablePicker by remember { mutableStateOf(value = false) }
    var showNewReservationSheet by remember { mutableStateOf(value = false) }

    // Default values for New Reservation Form
    var customerType by remember(showNewReservationSheet) { mutableStateOf(CustomerType.VISITOR) }
    var customerName by remember(showNewReservationSheet) { mutableStateOf("") }
    var guestCount by remember(showNewReservationSheet) { mutableIntStateOf(1) }

    // Default from/to from state.selectedTimeSlot
    var selectedFromTime by remember(showNewReservationSheet) {
        mutableStateOf(state.selectedTimeSlot?.from)
    }
    var selectedToTime by remember(showNewReservationSheet) {
        mutableStateOf(state.selectedTimeSlot?.to)
    }

    // Default table from state.selectedTable
    val defaultTableLabel = state.selectedTable?.let {
        stringResource(Strings.reservation_table_filter_label, it.tableNumber)
    }
    var selectedTableForNew by remember(showNewReservationSheet, defaultTableLabel) {
        mutableStateOf(defaultTableLabel)
    }

    val feedbackSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    if (showDatePicker) {
        BaseDatePicker(
            selectedDate = state.selectedDate,
            onDateSelected = { millis ->
                millis?.let {
                    postIntent(ReservationsContract.Intent.DateChanged(it))
                }
            },
            onDismiss = { showDatePicker = false },
            selectableDates = DatePickerDefaults.future30Days
        )
    }

    if (showTimePicker) {
        BaseOptionPicker(
            title = stringResource(Strings.reservation_select_time_title),
            subtitle = stringResource(Strings.reservation_select_time_subtitle),
            icon = ImageVector.vectorResource(Drawables.icon_clock),
            items = state.availableTimeSlots,
            selectedItem = state.selectedTimeSlot,
            itemLabel = { it.from },
            onItemSelect = { slot ->
                postIntent(ReservationsContract.Intent.TimeChanged(slot))
            },
            onDismiss = { showTimePicker = false }
        )
    }

    if (showTablePicker) {

        BaseOptionPicker(
            title = stringResource(Strings.reservation_select_table_title),
            subtitle = stringResource(Strings.reservation_select_table_subtitle),
            icon = ImageVector.vectorResource(Drawables.icon_table),
            items = state.availableTables,
            selectedItem = state.selectedTable,
            itemLabel = { stringResource(Strings.reservation_table_filter_label, it.tableNumber) },
            onItemSelect = { table ->
                postIntent(ReservationsContract.Intent.TableChanged(table))
            },
            onDismiss = { showTablePicker = false }
        )
    }

    if (showNewReservationSheet) {
        NewReservationBottomSheet(
            locationName = "48 Rustaveli Avenue",
            customerType = customerType,
            onCustomerTypeChanged = { customerType = it },
            customerName = customerName,
            onCustomerNameChanged = { customerName = it },
            customerSuggestions = emptyList(),
            onSuggestionSelected = { customerName = it },
            guestCount = guestCount,
            onGuestCountChanged = { guestCount = it },
            fromTimeSlots = state.availableTimeSlots.map { it.from },
            selectedFromTime = selectedFromTime,
            onFromTimeSelected = { fromTime ->
                selectedFromTime = fromTime
                selectedToTime = state.availableTimeSlots.find { it.from == fromTime }?.to
            },
            toTimeSlots = state.availableTimeSlots.map { it.to },
            selectedToTime = selectedToTime,
            onToTimeSelected = { selectedToTime = it },
            tables = state.availableTables.map { stringResource(Strings.reservation_table_filter_label, it.tableNumber) },
            selectedTable = selectedTableForNew,
            onTableSelected = { selectedTableForNew = it },
            onMakeReservation = {
                // TODO: Post intent to create reservation
                showNewReservationSheet = false
            },
            onDismissRequest = { showNewReservationSheet = false }
        )
    }

    AnimatedVisibility(
        visible = state.selectedReservationId.isNotEmpty(),
    ) {
        GiveFeedbackBottomSheet(
            sheetState = feedbackSheetState,
            postIntent = postIntent,
            state = state,

            )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = BaseTheme.dimens.dp16),
    ) {
        // Header
        Spacer(Modifier.height(BaseTheme.dimens.dp24))
        BaseText(
            text = stringResource(Strings.reservations_title),
            style = BaseTheme.style.s32Medium,
        )

        // Waiter Greeting!
        if (state.showWaiterVariant) {
            Spacer(Modifier.height(BaseTheme.dimens.dp20))
            WaiterGreetingBox(
                title = "Hello, ${state.waiterName}",
                role = stringResource(Strings.reservation_waiter_role)
            )
        }

        // Filters box
        if (state.showWaiterVariant) {
            Spacer(Modifier.height(BaseTheme.dimens.dp16))
            ReservationFilters(
                selectedDate = state.activeDisplayDate,
                selectedTime = state.selectedTimeSlot?.from
                    ?: stringResource(Strings.reservation_any_time),
                selectedTable = state.selectedTable?.let {
                    stringResource(Strings.reservation_table_filter_label, it.tableNumber)
                } ?: stringResource(Strings.reservation_any_table),
                onDateClick = { showDatePicker = true },
                onTimeClick = { showTimePicker = true },
                onTableClick = { showTablePicker = true }
            ) {
                postIntent(ReservationsContract.Intent.SearchReservations)
            }
        }

        // Summary Row
        if (state.showWaiterVariant) {
            Spacer(Modifier.height(BaseTheme.dimens.dp16))
            ReservationManagementBar(
                showText = state.showReservationSummary,
                reservationCount = state.reservations.size,
                reservationTime = if (state.lastSearchedTimeSlotId == null) {
                    stringResource(Strings.reservation_any_time)
                } else {
                    state.reservations.firstOrNull()?.timeFrom
                        ?: stringResource(Strings.reservation_any_time)
                },
                reservationDate = state.reservations.firstOrNull()?.displayDate
                    ?: state.selectedDisplayDate,
                onNewReservationClick = { showNewReservationSheet = true }
            )
        }

        // Reservation content
        Spacer(Modifier.height(BaseTheme.dimens.dp4))
        ReservationList(
            modifier = Modifier.weight(1f),
            reservations = state.reservations,
            onNoContentAction = navigateBookTable,
            hasLoaded = state.hasLoadedReservations,
            isWaiter = state.showWaiterVariant,
            navigateMenu = navigateMenu,
            postIntent = postIntent,
        )
    }
}

@DefaultPreview
@Composable
fun ReservationsContentPreview() {
    val mockReservations = listOf(
        ReservationsContract.ReservationListItem.User(UserReservationModel.mock),
    )
    ReservationsContent(
        state = ReservationsContract.State(
            reservations = mockReservations,
            availableTimeSlots = List(5) {
                TimeSlotModel(
                    it.toString(),
                    "${9 + it}:00 AM",
                    "${10 + it}:00 AM"
                )
            },
            showWaiterVariant = true,
            hasLoadedReservations = true
        ),
        postIntent = {},
        navigateMenu = { _, _ -> },
        navigateBookTable = {}
    )
}

// empty state
@DefaultPreview
@Composable
fun ReservationsEmptyContentPreview() {
    ReservationsContent(
        state = ReservationsContract.State(),
        postIntent = {},
        navigateMenu = { _, _ -> },
        navigateBookTable = {}
    )
}
