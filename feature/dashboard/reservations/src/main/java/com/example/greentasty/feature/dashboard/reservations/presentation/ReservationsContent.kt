package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toCloseOrderDetails
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.presentation.components.AnonymousFeedbackQrDialog
import com.example.greentasty.feature.dashboard.reservations.presentation.components.CloseOrderBottomSheet
import com.example.greentasty.feature.dashboard.reservations.presentation.components.CreateOrderBottomSheet
import com.example.greentasty.feature.dashboard.reservations.presentation.components.EditReservationBottomSheet
import com.example.greentasty.feature.dashboard.reservations.presentation.components.NewReservationBottomSheet
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationContainer
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationFilters
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationList
import com.example.greentasty.feature.dashboard.reservations.presentation.components.WaiterGreetingBox
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import com.example.greentasty.feature.dashboard.reservations.presentation.model.ReservationCardUiModel
import com.example.greentasty.feature.dashboard.shared.presentation.FeedbackContract
import com.example.greentasty.feature.dashboard.shared.presentation.components.GiveFeedbackBottomSheet
import com.example.greentasty.uikit.components.base.BaseDatePicker
import com.example.greentasty.uikit.components.base.BaseOptionPicker
import com.example.greentasty.uikit.components.base.BasePullToRefresh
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
    feedbackState: FeedbackContract.State,
    postFeedbackIntent: (FeedbackContract.Intent) -> Unit,
    navigateBookTable: () -> Unit,
    navigateMenu: (String, String) -> Unit,
    navigateCart: (String) -> Unit,
) {

    var showDatePicker by remember { mutableStateOf(value = false) }
    var showTimePicker by remember { mutableStateOf(value = false) }
    var showTablePicker by remember { mutableStateOf(value = false) }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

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

    state.selectedForCloseOrder?.let { reservation ->
        CloseOrderBottomSheet(
            details = reservation.toCloseOrderDetails(),
            isLoading = state.isLoading,
            onCloseOrderRequested = {
                postIntent(ReservationsContract.Intent.SwipeToClose(reservation.reservationId))
            },
            onDismissRequest = { postIntent(ReservationsContract.Intent.CloseOrderSheetDismissed) }
        )
    }

    if (state.showNewReservationSheet) {
        NewReservationBottomSheet(
            locationName = state.locationAddress ?: "",
            form = state.newReservationForm,
            onIntent = postIntent,
            customerSuggestions = state.newReservationForm.customerSearchResults,
            fromTimeSlots = state.availableTimeSlots,
            tables = state.availableTables,
            isCreateButtonEnabled = state.isCreateReservationAvailable
        )
    }

    if (state.showQrDialog) {
        AnonymousFeedbackQrDialog(
            qrBitmap = state.qrBitmap,
            onDismiss = { postIntent(ReservationsContract.Intent.DismissQrDialog) }
        )
    }

    AnimatedVisibility(
        visible = feedbackState.reservationId.isNotEmpty(),
    ) {
        GiveFeedbackBottomSheet(
            sheetState = sheetState,
            postIntent = postFeedbackIntent,
            state = feedbackState,
        )
    }

    AnimatedVisibility(
        visible = state.editedReservationModel != null
    ) {
        EditReservationBottomSheet(
            sheetState = sheetState,
            state = state,
            postIntent = postIntent
        )
    }

    AnimatedVisibility(
        visible = state.createOrderForm.reservationId.isNotEmpty()
    ) {
        CreateOrderBottomSheet(
            sheetState = sheetState,
            state = state.createOrderForm,
            postIntent = postIntent
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        // Fixed header
        Column(
            modifier = Modifier
                .padding(horizontal = BaseTheme.dimens.dp16)
                .statusBarsPadding()
        ) {
            Spacer(Modifier.height(BaseTheme.dimens.dp24))
            BaseText(
                text = stringResource(Strings.reservations_title),
                style = BaseTheme.style.s32Medium,
            )

            if (state.showWaiterVariant) {
                Spacer(Modifier.height(BaseTheme.dimens.dp20))
                WaiterGreetingBox(
                    name = state.waiterName,
                    role = stringResource(Strings.reservation_waiter_role),
                    onNewReservationClick = { postIntent(ReservationsContract.Intent.OpenNewReservationSheet) }
                )
            }
        }

        // Scrollable reservation list
        Box(modifier = Modifier.weight(1f)) {
            BasePullToRefresh(
                isRefreshing = state.isLoading,
                onRefresh = { postIntent(ReservationsContract.Intent.Refresh) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = BaseTheme.dimens.dp16)
                ) {
                    if (state.reservations.isEmpty() && state.isLoading && !state.hasLoadedReservations) {
                        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))
                        repeat(6) {
                            ReservationContainer(
                                model = ReservationCardUiModel.mock,
                                postIntent = postIntent,
                                navigateMenu = navigateMenu,
                                isLoading = true,
                                navigateCart = navigateCart
                            )
                            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))
                        }
                    }

                    Spacer(Modifier.height(BaseTheme.dimens.dp4))
                    ReservationList(
                        modifier = Modifier.weight(1f),
                        reservations = state.reservations,
                        onNoContentAction = navigateBookTable,
                        hasLoaded = state.hasLoadedReservations,
                        isWaiter = state.showWaiterVariant,
                        navigateMenu = navigateMenu,
                        postIntent = postIntent,
                        navigateCart = navigateCart,
                        showSummary = state.showReservationSummary,
                        reservationCount = state.reservations.size,
                        reservationTime = if (state.lastSearchedTimeSlotId == null) {
                            stringResource(Strings.reservation_any_time)
                        } else {
                            state.reservations.firstOrNull()?.timeFrom
                                ?: stringResource(Strings.reservation_any_time)
                        },
                        reservationDate = state.reservations.firstOrNull()?.displayDate
                            ?: state.selectedDisplayDate
                    )
                }
            }
        }

        // Compact filter bar pinned at bottom (waiter only)
        if (state.showWaiterVariant) {
            ReservationFilters(
                selectedDate = state.activeDisplayDate,
                selectedTime = state.selectedTimeSlot?.from
                    ?: stringResource(Strings.reservation_any_time),
                selectedTable = state.selectedTable?.let {
                    stringResource(Strings.reservation_table_filter_label, it.tableNumber)
                } ?: stringResource(Strings.reservation_any_table),
                onDateClick = { showDatePicker = true },
                onTimeClick = { showTimePicker = true },
                onTableClick = { showTablePicker = true },
                onSearchClick = { postIntent(ReservationsContract.Intent.SearchReservations) }
            )
        }
    }
}

@DefaultPreview
@Composable
fun NewReservationFormRefactoredPreview() {
    ReservationsContent(
        state = ReservationsContract.State(
            showNewReservationSheet = true,
            newReservationForm = ReservationsContract.NewReservationForm(
                customerType = CustomerType.EXISTING_CUSTOMER,
                customerName = "Jane Doe",
                guestCount = 2,
                selectedSlot = TimeSlotModel("ts1", "6:00 PM", "8:00 PM"),
                selectedTable = TableModel("t1", 12, 4)
            ),
            availableTimeSlots = listOf(
                TimeSlotModel("ts1", "6:00 PM", "8:00 PM"),
                TimeSlotModel("ts2", "8:00 PM", "10:00 PM")
            ),
            availableTables = listOf(
                TableModel("t1", 12, 4),
                TableModel("t2", 14, 2)
            ),
            showWaiterVariant = true
        ),
        postIntent = {},
        feedbackState = FeedbackContract.State(),
        postFeedbackIntent = {},
        navigateMenu = { _, _ -> },
        navigateBookTable = {},
        navigateCart = {}
    )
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
        feedbackState = FeedbackContract.State(),
        postFeedbackIntent = {},
        navigateMenu = { _, _ -> },
        navigateBookTable = {},
        navigateCart = { }
    )
}

// empty state
@DefaultPreview
@Composable
fun ReservationsEmptyContentPreview() {
    ReservationsContent(
        state = ReservationsContract.State(),
        postIntent = {},
        feedbackState = FeedbackContract.State(),
        postFeedbackIntent = {},
        navigateMenu = { _, _ -> },
        navigateBookTable = {},
        navigateCart = {}
    )
}
