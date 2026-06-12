package com.example.greentasty.feature.dashboard.book_table.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.navigation.NavHostController
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.components.rememberAuthGuard
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookTableContent(
    state: BookTableContract.State,
    modifier: Modifier = Modifier,
    postIntent: (BookTableContract.Intent) -> Unit = {}
) {
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    val navHostController = LocalNavigation.current.navController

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

    BaseScaffold(
        modifier = modifier.fillMaxSize(),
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
        containerColor = BaseTheme.palette.neutral900
    ) {
        BaseDropdown(
            items = state.locations,
            selectedItem = state.selectedLocation.ifEmpty { null },
            onItemSelected = { postIntent(BookTableContract.Intent.LocationChanged(it)) },
            placeholder = stringResource(Strings.reservation_all_locations),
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

        Spacer(BaseTheme.dimens.dp8)

        BaseButton(
            text = stringResource(Strings.reservation_find_table),
            onClick = {
                authGuard.requireAuth(isGuest = accountInfo.role == AuthenticationRole.GUEST) {
                    postIntent(BookTableContract.Intent.FindTable)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}


@Composable
private fun ReservationFieldPlaceholder(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val contentColor = if (enabled) BaseTheme.palette.neutral900 else BaseTheme.palette.neutral400
    val backgroundColor = if (enabled) BaseTheme.palette.neutral0 else BaseTheme.palette.neutral100
    val borderColor =
        if (enabled) BaseTheme.palette.neutral200 else BaseTheme.palette.neutral200 // Keep it same or lighter? Let's use neutral200

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.dp48)
            .clip(RoundedCornerShape(BaseTheme.dimens.dp8))
            .border(
                width = BaseTheme.dimens.dp1,
                color = borderColor,
                shape = RoundedCornerShape(BaseTheme.dimens.dp8)
            )
            .background(backgroundColor)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = BaseTheme.dimens.dp12),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
        )
        Text(
            text = label,
            style = BaseTheme.style.s14Regular,
            color = contentColor,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = ImageVector.vectorResource(Drawables.icon_arrow_down),
            contentDescription = null,
            tint = contentColor
        )
    }
}

@DefaultPreview
@Composable
fun BookTableContentPreview() {
    BookTableContent(
        state = BookTableContract.State(
            locations = listOf(
                "48 Rustaveli Avenue",
                "14 Baratashvili Street",
                "9 Abashidze Street"
            ),
            selectedLocation = "48 Rustaveli Avenue",
            selectedDate = "Mar 14, 2028",
            selectedTime = "12:15 p.m.",
            guestCount = 4
        )
    )
}
