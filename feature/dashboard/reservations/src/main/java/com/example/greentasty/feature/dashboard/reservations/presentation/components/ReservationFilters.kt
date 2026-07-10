package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import com.example.greentasty.core.common.constants.Strings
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
    Column(modifier = modifier.fillMaxWidth()) {
        HorizontalDivider(color = BaseTheme.palette.neutral200)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BaseTheme.palette.neutral0)
                .padding(horizontal = BaseTheme.dimens.dp16, vertical = BaseTheme.dimens.dp12),
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CompactFilterChip(
                modifier = Modifier.weight(1f),
                label = selectedDate.ifEmpty { stringResource(Strings.reservation_select_date) },
                icon = ImageVector.vectorResource(Drawables.icon_calendar),
                onClick = onDateClick
            )
            CompactFilterChip(
                modifier = Modifier.weight(1f),
                label = selectedTime.ifEmpty { stringResource(Strings.reservation_select_time) },
                icon = ImageVector.vectorResource(Drawables.icon_clock),
                onClick = onTimeClick
            )
            CompactFilterChip(
                modifier = Modifier.weight(1f),
                label = selectedTable,
                icon = ImageVector.vectorResource(Drawables.icon_table),
                onClick = onTableClick
            )
            Box(
                modifier = Modifier
                    .size(BaseTheme.dimens.dp48)
                    .clip(RoundedCornerShape(BaseTheme.dimens.dp12))
                    .background(BaseTheme.palette.green500)
                    .clickable(onClick = onSearchClick),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(Drawables.icon_search),
                    contentDescription = stringResource(Strings.common_search),
                    tint = BaseTheme.palette.neutral0,
                    modifier = Modifier.size(BaseTheme.dimens.dp20)
                )
            }
        }
    }
}

@Composable
private fun CompactFilterChip(
    modifier: Modifier = Modifier,
    label: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .height(BaseTheme.dimens.dp48)
            .clip(RoundedCornerShape(BaseTheme.dimens.dp12))
            .border(
                width = BaseTheme.dimens.dp1,
                color = BaseTheme.palette.neutral200,
                shape = RoundedCornerShape(BaseTheme.dimens.dp12)
            )
            .background(BaseTheme.palette.neutral0)
            .clickable(onClick = onClick)
            .padding(horizontal = BaseTheme.dimens.dp8),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BaseTheme.palette.neutral600,
            modifier = Modifier.size(BaseTheme.dimens.dp16)
        )
        Text(
            text = label,
            style = BaseTheme.style.s12Regular,
            color = BaseTheme.palette.neutral900,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@DefaultPreview
@Composable
private fun ReservationFiltersPreview() {
    ReservationFilters(
        selectedDate = "Jul 02",
        selectedTime = "Any time",
        selectedTable = "Any table",
        onDateClick = {},
        onTimeClick = {},
        onTableClick = {},
        onSearchClick = {}
    )
}
