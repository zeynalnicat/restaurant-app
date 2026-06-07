package com.example.greentasty.feature.auth.shared.components

import androidx.compose.ui.graphics.Color
import com.example.greentasty.core.common.constants.Strings

enum class PasswordStrength(val title: Int, val color: Color) {
    WEAK(
        title = Strings.auth_validation_password_strength_weak,
        color = Color.Red
    ),
    STRONG(
        title = Strings.auth_validation_password_strength_strong,
        color = Color.Green
    )
}