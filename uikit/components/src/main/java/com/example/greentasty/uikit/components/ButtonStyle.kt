package com.example.greentasty.uikit.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.theme.BaseTheme


data class ButtonStyle(
    val containerColor: Color,
    val contentColor: Color,
    val borderColor: Color,
    val pressedColor: Color,

    ) {

    companion object {
        val Primary: ButtonStyle
            @Composable
            get() = ButtonStyle(
                containerColor = BaseTheme.palette.green200,
                contentColor = BaseTheme.palette.neutral0,
                borderColor = BaseTheme.palette.green200,
                pressedColor = BaseTheme.palette.green300
            )

        val Secondary: ButtonStyle
            @Composable
            get() = ButtonStyle(
                containerColor = BaseTheme.palette.neutral0,
                contentColor = BaseTheme.palette.green200,
                borderColor = BaseTheme.palette.green200,
                pressedColor = BaseTheme.palette.green100
            )
    }
}
