package com.example.greentasty.feature.dashboard.book_table.presentation.book_table

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.manager.LoadingManager
import com.example.greentasty.feature.dashboard.book_table.domain.model.LocationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.book_table.presentation.components.BookTableResults
import com.example.greentasty.feature.dashboard.book_table.presentation.components.ReservationModal
import com.example.greentasty.feature.dashboard.shared.components.GuestPicker
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDatePicker
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseFieldPlaceholder
import com.example.greentasty.uikit.components.base.BaseOptionPicker
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.DatePickerDefaults
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.components.rememberAuthGuard
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookTableContent(
    state: BookTableContract.State,
    modifier: Modifier = Modifier,
    postIntent: (BookTableContract.Intent) -> Unit = {}
) {
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    val isLoading by LoadingManager.isLoading.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val navHostController: NavHostController = LocalNavigation.current.navController

    val authGuard = rememberAuthGuard(navHostController)
    authGuard.AuthSheet()

    val accountInfo = LocalAccountInfo.current

    if (showDatePicker) {
        BaseDatePicker(
            selectedDate = state.selectedDate,
            selectableDates = DatePickerDefaults.future30Days,
            onDateSelected = { millis ->
                millis?.let {
                    postIntent(BookTableContract.Intent.DateChanged(it))
                }
            },
            onDismiss = { showDatePicker = false }
        )
    }

    if (showTimePicker) {
        BaseOptionPicker(
            title = stringResource(Strings.reservation_select_time_title),
            subtitle = stringResource(Strings.reservation_time_interval_subtitle),
            icon = ImageVector.vectorResource(Drawables.icon_clock),
            selectedItem = state.selectedTime,
            items = state.availableTimeSlots,
            itemLabel = { it },
            onItemSelect = { time ->
                postIntent(BookTableContract.Intent.TimeChanged(time))
            },
            onDismiss = { showTimePicker = false }
        )
    }

    if (state.isReservationModalVisible && (state.selectedTable != null || state.confirmedReservation != null)) {
        BaseBottomSheet(
            onDismissRequest = { postIntent(BookTableContract.Intent.CloseReservationModal) },
            sheetState = sheetState,
            containerColor = BaseTheme.palette.neutral100,
            dragHandleColor = BaseTheme.palette.neutral600
        ) {
            ReservationModal(
                table = state.selectedTable,
                guestCount = state.reservationGuestCount,
                endTime = state.reservationEndTime,
                selectedSlot = state.selectedSlot,
                confirmedReservation = state.confirmedReservation,
                onClose = {
                    scope.launch {
                        sheetState.hide()
                    }.invokeOnCompletion {
                        if (!sheetState.isVisible) {
                            postIntent(BookTableContract.Intent.CloseReservationModal)
                        }
                    }
                },
                onGuestsChanged = { postIntent(BookTableContract.Intent.ReservationGuestsChanged(it)) },
                onSlotChanged = { postIntent(BookTableContract.Intent.ReservationSlotChanged(it)) },
                onMakeReservation = { postIntent(BookTableContract.Intent.MakeReservation) },
                onCancel = { postIntent(BookTableContract.Intent.CancelReservation(it)) },
                onEdit = { postIntent(BookTableContract.Intent.EditReservation(it)) },
                editReservationId = state.editedReservationId
            )
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = BaseTheme.palette.neutral950)
    ) {
        Image(
            painter = painterResource(Drawables.book_table_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.2f
        )

        BaseScaffold(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = BaseTheme.dimens.dp16),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12),
            scrollState = rememberScrollState(),
            topBar = {
                BaseAppBar(
                    leading = {
                        BaseText(
                            text = stringResource(Strings.book_table_title),
                            style = BaseTheme.style.s32Medium,
                            color = BaseTheme.palette.green200
                        )
                    },
                    backgroundColor = Color.Transparent
                )
            },
            containerColor = Color.Transparent
        ) {
            BaseDropdown(
                items = state.locations,
                selectedItem = state.selectedLocation,
                onItemSelected = { postIntent(BookTableContract.Intent.LocationChanged(it)) },
                placeholder = stringResource(Strings.reservation_all_locations),
                itemLabel = { it.name },
                disabledTextColor = BaseTheme.palette.neutral900,
                leadingIcon = ImageVector.vectorResource(Drawables.icon_location),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = BaseTheme.dimens.dp16)
                    .testTag("locationDropdown")
            )

            BaseFieldPlaceholder(
                label = state.selectedDate.ifEmpty { stringResource(Strings.reservation_select_date) },
                icon = ImageVector.vectorResource(Drawables.icon_calendar),
                onClick = { showDatePicker = true },
                modifier = Modifier
                    .padding(horizontal = BaseTheme.dimens.dp16)
                    .testTag("dateField")
            )

            BaseFieldPlaceholder(
                label = state.selectedTime.ifEmpty { stringResource(Strings.reservation_select_time) },
                icon = ImageVector.vectorResource(Drawables.icon_clock),
                enabled = state.selectedDate.isNotEmpty(),
                onClick = { showTimePicker = true },
                modifier = Modifier
                    .padding(horizontal = BaseTheme.dimens.dp16)
                    .testTag("timeField")
            )

            GuestPicker(
                count = state.guestCount,
                onCountChanged = { postIntent(BookTableContract.Intent.GuestsChanged(it)) },
                modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp16)
            )

            BaseButton(
                text = stringResource(Strings.reservation_find_table),
                onClick = {
                    authGuard.requireAuth(
                        accountInfo.role == AuthenticationRole.GUEST
                    ) {
                        postIntent(BookTableContract.Intent.FindTable)
                    }
                },
                enabled = state.isFindTableEnabled && !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = BaseTheme.dimens.dp16)
                    .testTag("findTableButton")
            )

            Spacer(Modifier.height(BaseTheme.dimens.dp16))

            if (state.tables.isNotEmpty()) {
                BookTableResults(
                    tables = state.tables,
                    onSlotClick = { table, slot ->
                        postIntent(BookTableContract.Intent.SelectSlot(table, slot))
                    },
                    modifier = Modifier.testTag("tableResults")
                )
            } else if (state.isSearchPerformed) {
                BaseText(
                    text = AppErrors.noTablesAvailable,
                    style = BaseTheme.style.s20Medium,
                    textAlign = TextAlign.Center,
                    color = BaseTheme.palette.neutral0,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = BaseTheme.dimens.dp16)
                        .testTag("noTablesMessage")
                )
            }
        }
    }
}


@DefaultPreview
@Composable
fun BookTableContentPreview() {
    BookTableContent(
        state = BookTableContract.State(
            locations = listOf(
                LocationModel(
                    id = "1",
                    name = "Khatai strict, 52"
                ),
                LocationModel(
                    id = "2",
                    name = "Nakchivan street, 152"
                ),
                LocationModel(
                    id = "3",
                    name = "Hazi aslanov streer, 29"
                )
            ),
            selectedLocation = LocationModel(
                id = "1",
                name = "Khatai strict, 52"
            ),
            selectedDate = "Mar 14, 2028",
            selectedTime = "12:15 p.m.",
            guestCount = 4,
            tables = listOf(
                TableModel(
                    tableId = "1",
                    tableNumber = 1,
                    capacity = 4,
                    locationAddress = "43 Rustaveli Avenue",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/4/45/View_of_Tbilisi_from_Tabori_Church_2023-10-08-2.jpg",
                    date = "Oct 14, 2024",
                    availableSlots = listOf(
                        TimeSlotModel("1", "10:30 a.m.", "12:00 p.m."),
                        TimeSlotModel("2", "12:15 p.m.", "1:45 p.m."),
                        TimeSlotModel("3", "2:00 p.m.", "3:30 p.m."),
                        TimeSlotModel("4", "3:45 p.m.", "5:15 p.m."),
                        TimeSlotModel("5", "5:30 p.m.", "7:00 p.m.")
                    )
                )
            )
        )
    )
}