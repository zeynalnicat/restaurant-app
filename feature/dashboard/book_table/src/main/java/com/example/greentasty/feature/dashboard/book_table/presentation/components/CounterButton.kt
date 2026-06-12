package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun CounterButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val borderColor = if (enabled) BaseTheme.palette.green200
    else BaseTheme.palette.neutral400

    val iconColor = if (enabled) BaseTheme.palette.green200
    else BaseTheme.palette.neutral400

    Box(
        modifier = modifier
            .height(BaseTheme.dimens.dp32)
            .clip(RoundedCornerShape(BaseTheme.dimens.dp8))
            .border(
                width = BaseTheme.dimens.dp1,
                color = borderColor,
                shape = RoundedCornerShape(BaseTheme.dimens.dp8)
            )
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier.padding(horizontal = 8.dp),
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
        )
    }
}

@DefaultPreview
@Composable
fun CounterButtonPreview() {
    CounterButton(
        icon = ImageVector.vectorResource(Drawables.icon_plus),
        onClick = {}
    )
}