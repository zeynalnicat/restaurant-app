package com.example.validation.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.theme.BaseTheme

enum class PasswordStrength {
    Weak,
    Strong;

    val color: Color
        @Composable get() = when (this) {
            Weak -> BaseTheme.palette.red400
            Strong -> BaseTheme.palette.green200
        }
}
