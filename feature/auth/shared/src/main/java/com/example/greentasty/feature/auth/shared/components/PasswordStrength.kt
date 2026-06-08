package com.example.greentasty.feature.auth.shared.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.theme.BaseTheme

enum class PasswordStrength(val title: Int) {
    WEAK(
        title = Strings.auth_validation_password_strength_weak,
    ),
    STRONG(
        title = Strings.auth_validation_password_strength_strong,
    );

    val color: Color
        @Composable get() = when (this) {
            WEAK -> BaseTheme.palette.red400
            STRONG -> BaseTheme.palette.green200
        }
}