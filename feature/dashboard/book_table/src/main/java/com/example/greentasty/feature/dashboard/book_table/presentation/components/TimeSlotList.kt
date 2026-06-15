package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun TimeSlotList(
    slots: List<TimeSlotModel>,
    onSlotClick: (TimeSlotModel) -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember(slots) { mutableStateOf(false) }
    val displaySlots = remember(isExpanded, slots) {
        if (isExpanded) slots else slots.take(3)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(),
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12)
    ) {
        displaySlots.forEach { slot ->
            TimeSlotItem(
                text = "${slot.from} - ${slot.to}",
                onClick = { onSlotClick(slot) }
            )
        }

        if (!isExpanded && slots.size > 3) {
            TimeSlotItem(
                text = stringResource(Strings.book_table_show_all),
                iconRes = Drawables.icon_plus,
                horizontalArrangement = Arrangement.spacedBy(
                    space = BaseTheme.dimens.dp8,
                    alignment = Alignment.CenterHorizontally
                ),
                onClick = { isExpanded = true }
            )
        }
    }
}

@DefaultPreview
@Composable
private fun TimeSlotListPreview() {
    TimeSlotList(
        slots = listOf(
            TimeSlotModel("1", "10:30 a.m.", "12:00 p.m."),
            TimeSlotModel("2", "12:15 p.m.", "1:45 p.m."),
            TimeSlotModel("3", "2:00 p.m.", "3:30 p.m.")
        ),
        onSlotClick = {}
    )
}
