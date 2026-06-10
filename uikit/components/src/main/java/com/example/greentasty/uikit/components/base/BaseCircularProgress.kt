package com.example.greentasty.uikit.components.base

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseCircularProgress(
    modifier: Modifier = Modifier,
    color: Color = BaseTheme.palette.neutral0
){
    CircularProgressIndicator(
        color = color,
        strokeWidth = BaseTheme.dimens.dp2,
        modifier = modifier
    )
}