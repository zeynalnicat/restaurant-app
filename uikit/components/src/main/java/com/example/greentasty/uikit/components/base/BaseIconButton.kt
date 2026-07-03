package com.example.greentasty.uikit.components.base

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseIconButton(
    iconRes: Int,
    modifier: Modifier = Modifier,
    color: Color = BaseTheme.palette.neutral100,
    enabled: Boolean = true,
    contentDescription: String? = null,
    onClick: () -> Unit,
) {
    IconButton(
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = Color.Transparent,

            )
        ,
        modifier = modifier,
        onClick = onClick,
        enabled = enabled,
        content = {
            Icon(
                painter = painterResource(iconRes),
                tint = color,
                contentDescription = contentDescription
            )
        }
    )
}