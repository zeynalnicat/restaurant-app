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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
import com.example.greentasty.feature.dashboard.reservations.presentation.components.GiveFeedbackBottomSheet
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationFilters
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationList
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationManagementBar
import com.example.greentasty.feature.dashboard.reservations.presentation.components.WaiterGreetingBox
import com.example.greentasty.uikit.components.base.BaseDatePicker
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTimePicker
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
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
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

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
        BaseTimePicker(
            selectedTime = state.selectedTime,
            times = state.availableTimeSlots,
            title = stringResource(Strings.reservation_select_time_title),
            subtitle = stringResource(Strings.reservation_time_interval_subtitle),
            onTimeSelected = { time ->
                postIntent(ReservationsContract.Intent.TimeChanged(time))
            },
            onDismiss = { showTimePicker = false },
        )
    }

    AnimatedVisibility(
       visible = state.selectedReservationId.isNotEmpty(),
    ) {
        GiveFeedbackBottomSheet(
            sheetState = sheetState,
            postIntent = postIntent,
            state = state,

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
                onDateClick = { showDatePicker = true },
                onTimeClick = { showTimePicker = true },
                onTableClick = { }
            ) {
                // search click here
            }
        }

        // Summary Row
        if (state.showManagementBar) {
            Spacer(Modifier.height(BaseTheme.dimens.dp16))
            ReservationManagementBar(
                reservationCount = state.reservations.size,
                onNewReservationClick = { }
            )
        }

        // Reservation content
        Spacer(Modifier.height(BaseTheme.dimens.dp4))
        ReservationList(
            modifier = Modifier.weight(1f),
            reservations = state.reservations,
            onNoContentAction = navigateBookTable,
            navigateMenu = navigateMenu,
            postIntent = postIntent,
        )
    }
}

@DefaultPreview
@Composable
fun ReservationsContentPreview() {
    ReservationsContent(
        state = ReservationsContract.State(
            reservations = List(3) { ReservationsModel.mock.copy(reservationId = it.toString()) }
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
