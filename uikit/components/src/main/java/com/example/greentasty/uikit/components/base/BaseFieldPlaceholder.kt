package com.example.greentasty.uikit.components.base

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.Dp
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun BaseFieldPlaceholder(
    modifier: Modifier = Modifier,
    label: String,
    icon: ImageVector,
    iconSize: Dp = BaseTheme.dimens.dp24,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    val contentColor = if (enabled) BaseTheme.palette.neutral900 else BaseTheme.palette.neutral400
    val backgroundColor = if (enabled) BaseTheme.palette.neutral0 else BaseTheme.palette.neutral100
    val borderColor = if (enabled) BaseTheme.palette.neutral200 else BaseTheme.palette.neutral200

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
            modifier = Modifier.size(iconSize),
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
    }
}

@DefaultPreview
@Composable
fun BaseFieldPlaceholderPreview() {
    BaseFieldPlaceholder(
        label = "Date",
        icon = ImageVector.vectorResource(Drawables.icon_calendar),
        onClick = {}
    )
}
