package com.example.greentasty.feature.dashboard.book_table.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun BookTableContent(
    state: BookTableContract.State,
    modifier: Modifier = Modifier,
    postIntent: (BookTableContract.Intent) -> Unit = {}
) {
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
        // Location Dropdown
        BaseDropdown(
            items = state.locations,
            selectedItem = state.selectedLocation.ifEmpty { null },
            onItemSelected = { postIntent(BookTableContract.Intent.LocationChanged(it)) },
            placeholder = stringResource(Strings.reservation_all_locations),
            leadingIcon = ImageVector.vectorResource(Drawables.icon_location),
            modifier = Modifier.fillMaxWidth()
        )

        // Date Picker Placeholder
        ReservationFieldPlaceholder(
            label = state.selectedDate.ifEmpty { stringResource(Strings.reservation_select_date) },
            icon = ImageVector.vectorResource(Drawables.icon_calendar),
            onClick = { /* TODO: Show Date Picker */ }
        )

        // Time Picker Placeholder
        ReservationFieldPlaceholder(
            label = state.selectedTime.ifEmpty { stringResource(Strings.reservation_select_time) },
            icon = ImageVector.vectorResource(Drawables.icon_clock),
            onClick = { /* TODO: Show Time Picker */ }
        )

        // Guest Picker
        GuestPicker(
            count = state.guestCount,
            onCountChanged = { postIntent(BookTableContract.Intent.GuestsChanged(it)) }
        )

        Spacer(BaseTheme.dimens.dp8)

        BaseButton(
            text = stringResource(Strings.reservation_find_table),
            onClick = { postIntent(BookTableContract.Intent.FindTable) },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun ReservationFieldPlaceholder(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.dp48)
            .clip(RoundedCornerShape(BaseTheme.dimens.dp8))
            .border(
                width = BaseTheme.dimens.dp1,
                color = BaseTheme.palette.neutral200,
                shape = RoundedCornerShape(BaseTheme.dimens.dp8)
            )
            .background(BaseTheme.palette.neutral0)
            .clickable(onClick = onClick)
            .padding(horizontal = BaseTheme.dimens.dp12),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BaseTheme.palette.neutral900,
        )
        Text(
            text = label,
            style = BaseTheme.style.s14Regular,
            color = BaseTheme.palette.neutral900,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = ImageVector.vectorResource(Drawables.icon_arrow_down),
            contentDescription = null,
            tint = BaseTheme.palette.neutral900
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
