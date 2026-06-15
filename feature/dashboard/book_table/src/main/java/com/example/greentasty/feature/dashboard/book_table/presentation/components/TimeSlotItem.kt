package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.modifier.applyIf
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun TimeSlotItem(
    text: String,
    modifier: Modifier = Modifier,
    iconRes: Int? = Drawables.icon_clock,
    textColor: Color = BaseTheme.palette.neutral900,
    borderColor: Color = BaseTheme.palette.green200,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.spacedBy(BaseTheme.dimens.dp8),
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .applyIf(onClick != null) {
                clickable { onClick?.invoke() }
            }
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(BaseTheme.dimens.dp8)
            )
            .padding(
                horizontal = BaseTheme.dimens.dp8,
                vertical = BaseTheme.dimens.dp12
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = horizontalArrangement
    ) {
        if (iconRes != null) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(BaseTheme.dimens.dp16),
                tint = BaseTheme.palette.green200
            )
        }
        BaseText(
            text = text,
            color = textColor
        )
    }
}

@DefaultPreview
@Composable
private fun TimeSlotItemPreview() {
    TimeSlotItem(
        text = "10:30 a.m. - 12:00 p.m."
    )
}
