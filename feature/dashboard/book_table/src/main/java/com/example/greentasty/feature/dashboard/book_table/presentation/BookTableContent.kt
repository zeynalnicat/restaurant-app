package com.example.greentasty.feature.dashboard.book_table.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.book_table.domain.LocationModel
import com.example.greentasty.feature.dashboard.book_table.presentation.components.BookTableDatePicker
import com.example.greentasty.feature.dashboard.book_table.presentation.components.BookTableTimePicker
import com.example.greentasty.feature.dashboard.book_table.presentation.components.GuestPicker
import com.example.greentasty.feature.dashboard.book_table.presentation.components.ReservationFieldPlaceholder
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseScaffold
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
            contentPadding = PaddingValues(BaseTheme.dimens.dp16),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12),
            topBar = {
                BaseAppBar(
                    leading = {
                        Text(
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
                leadingIcon = ImageVector.vectorResource(Drawables.icon_location),
                modifier = Modifier.fillMaxWidth()
            )

            ReservationFieldPlaceholder(
                label = state.selectedDate.ifEmpty { stringResource(Strings.reservation_select_date) },
                icon = ImageVector.vectorResource(Drawables.icon_calendar),
                onClick = { showDatePicker = true }
            )

            ReservationFieldPlaceholder(
                label = state.selectedTime.ifEmpty { stringResource(Strings.reservation_select_time) },
                icon = ImageVector.vectorResource(Drawables.icon_clock),
                enabled = state.selectedDate.isNotEmpty(),
                onClick = { showTimePicker = true }
            )

            GuestPicker(
                count = state.guestCount,
                onCountChanged = { postIntent(BookTableContract.Intent.GuestsChanged(it)) }
            )

            BaseButton(
                text = stringResource(Strings.reservation_find_table),
                onClick = { postIntent(BookTableContract.Intent.FindTable) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(BaseTheme.dimens.dp16))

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
            guestCount = 4
        )
    )
}
