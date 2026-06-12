package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookTableTimePicker(
    selectedTime: String,
    times: List<String>,
    onTimeSelected: (String) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(),
) {
    val scope = rememberCoroutineScope()
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = BaseTheme.palette.neutral0,
        dragHandle = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = BaseTheme.dimens.dp12),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 32.dp, height = 4.dp)
                        .clip(RoundedCornerShape(100.dp))
                        .background(BaseTheme.palette.neutral200)
                )
            }
        },
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BaseTheme.dimens.dp16)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(Drawables.icon_clock),
                    contentDescription = null,
                    tint = BaseTheme.palette.neutral900,
                    modifier = Modifier.size(BaseTheme.dimens.dp24)
                )
                Spacer(BaseTheme.dimens.dp12)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(Strings.reservation_select_time_title),
                        style = BaseTheme.style.s16SemiBold,
                        color = BaseTheme.palette.neutral900
                    )
                    Text(
                        text = stringResource(Strings.reservation_time_interval_subtitle),
                        style = BaseTheme.style.s12Regular,
                        color = BaseTheme.palette.neutral400
                    )
                }
                Text(
                    text = "✕",
                    fontSize = 18.sp,
                    color = BaseTheme.palette.neutral900,
                    modifier = Modifier
                        .clickable {
                            scope.launch {
                                sheetState.hide()
                                onDismiss()
                            }
                        }
                        .padding(BaseTheme.dimens.dp8)
                )
            }

            Spacer(BaseTheme.dimens.dp16)

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = BaseTheme.dimens.dp32)
                    .clip(RoundedCornerShape(BaseTheme.dimens.dp12))
            ) {
                items(times) { time ->
                    TimeSlotItem(
                        time = time,
                        isSelected = time == selectedTime,
                    ) {
                        onTimeSelected(time)
                        scope.launch {
                            sheetState.hide()
                            onDismiss()
                        }
                    }
                    HorizontalDivider(color = BaseTheme.palette.neutral100)
                }
            }
        }
    }
}

@Composable
private fun TimeSlotItem(
    time: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .background(if (isSelected) BaseTheme.palette.green200.copy(alpha = 0.1f) else BaseTheme.palette.neutral0)
            .padding(vertical = BaseTheme.dimens.dp8, horizontal = BaseTheme.dimens.dp4),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = BaseTheme.palette.green200,
                unselectedColor = BaseTheme.palette.neutral400
            )
        )
        Spacer(BaseTheme.dimens.dp8)
        Text(
            text = time,
            style = BaseTheme.style.s14Medium,
            color = if (isSelected) BaseTheme.palette.green200 else BaseTheme.palette.neutral900
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@DefaultPreview
@Composable
private fun BookTableTimePickerPreview() {
    BookTableTimePicker(
        selectedTime = "5:00 PM",
        times = listOf("5:00 PM", "5:30 PM", "6:00 PM", "6:30 PM"),
        onTimeSelected = {},
        onDismiss = {}
    )
}
