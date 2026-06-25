package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseFieldPlaceholder
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationFilters(
    modifier: Modifier = Modifier,
    selectedDate: String,
    selectedTime: String,
    selectedTable: String,
    onDateClick: () -> Unit,
    onTimeClick: () -> Unit,
    onTableClick: () -> Unit,
    onSearchClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = BaseTheme.dimens.dp12,
                shape = RoundedCornerShape(BaseTheme.dimens.dp16)
            )
            .background(
                color = BaseTheme.palette.neutral0,
                shape = RoundedCornerShape(BaseTheme.dimens.dp16)
            )
            .padding(BaseTheme.dimens.dp8)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
        ) {
            BaseFieldPlaceholder(
                label = selectedDate.ifEmpty { stringResource(Strings.reservation_select_date) },
                icon = ImageVector.vectorResource(Drawables.icon_calendar),
                iconSize = BaseTheme.dimens.dp20,
                onClick = onDateClick
            )

            BaseFieldPlaceholder(
                label = selectedTime.ifEmpty { stringResource(Strings.reservation_select_time) },
                icon = ImageVector.vectorResource(Drawables.icon_clock),
                iconSize = BaseTheme.dimens.dp20,
                onClick = onTimeClick
            )

            BaseFieldPlaceholder(
                label = selectedTable,
                icon = ImageVector.vectorResource(Drawables.icon_table),
                iconSize = BaseTheme.dimens.dp20,
                onClick = onTableClick
            )

            BaseButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(Strings.common_search),
                onClick = onSearchClick,
            )
        }
    }
}

@DefaultPreview
@Composable
private fun ReservationFiltersPreview() {
    ReservationFilters(
        selectedDate = "Oct 12, 2024",
        selectedTime = "10:30 AM",
        selectedTable = "Table 3",
        onDateClick = {},
        onTimeClick = {},
        onTableClick = {},
        onSearchClick = {}
    )
}
