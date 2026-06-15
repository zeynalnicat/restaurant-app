package com.example.greentasty.feature.dashboard.book_table.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.core.common.LoadingManager
import com.example.greentasty.core.common.constants.AppErrors
import androidx.navigation.NavHostController
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.book_table.domain.LocationModel
import com.example.greentasty.feature.dashboard.book_table.domain.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.TimeSlotModel
import com.example.greentasty.feature.dashboard.book_table.presentation.components.BookTableDatePicker
import com.example.greentasty.feature.dashboard.book_table.presentation.components.BookTableResults
import com.example.greentasty.feature.dashboard.book_table.presentation.components.BookTableTimePicker
import com.example.greentasty.feature.dashboard.book_table.presentation.components.GuestPicker
import com.example.greentasty.feature.dashboard.book_table.presentation.components.ReservationFieldPlaceholder
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.components.rememberAuthGuard
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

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

    val navHostController: NavHostController = LocalNavigation.current.navController

    val authGuard = rememberAuthGuard(navHostController)
    authGuard.AuthSheet()

    val accountInfo = LocalAccountInfo.current

    if (showDatePicker) {
        BookTableDatePicker(
            state = state,
            onDateSelected = { millis ->
                millis?.let {
                    postIntent(BookTableContract.Intent.DateChanged(it))
                }
            },
            onDismiss = { showDatePicker = false }
        )
    }

    if (showTimePicker) {
        BookTableTimePicker(
            selectedTime = state.selectedTime,
            times = state.availableTimeSlots,
            onTimeSelected = { time ->
                postIntent(BookTableContract.Intent.TimeChanged(time))
            },
            onDismiss = { showTimePicker = false }
        )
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
            )

            ReservationFieldPlaceholder(
                label = state.selectedDate.ifEmpty { stringResource(Strings.reservation_select_date) },
                icon = ImageVector.vectorResource(Drawables.icon_calendar),
                onClick = { showDatePicker = true },
                modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp16)
            )

            ReservationFieldPlaceholder(
                label = state.selectedTime.ifEmpty { stringResource(Strings.reservation_select_time) },
                icon = ImageVector.vectorResource(Drawables.icon_clock),
                enabled = state.selectedDate.isNotEmpty(),
                onClick = { showTimePicker = true },
                modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp16)
            )

            GuestPicker(
                count = state.guestCount,
                onCountChanged = { postIntent(BookTableContract.Intent.GuestsChanged(it)) },
                modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp16)
            )

            BaseButton(
                text = stringResource(Strings.reservation_find_table),
                onClick = { postIntent(BookTableContract.Intent.FindTable) },
                enabled = state.isFindTableEnabled && !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = BaseTheme.dimens.dp16)
            )

            Spacer(Modifier.height(BaseTheme.dimens.dp16))

            if (state.tables.isNotEmpty()) {
                BookTableResults(tables = state.tables)
            } else if (state.isSearchPerformed) {
                Text(
                    text = AppErrors.noTablesAvailable,
                    style = BaseTheme.style.s20Medium,
                    textAlign = TextAlign.Center,
                    color = BaseTheme.palette.neutral0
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