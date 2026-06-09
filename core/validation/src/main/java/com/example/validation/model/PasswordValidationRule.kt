package com.example.validation.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.theme.BaseTheme

data class PasswordValidationRule(
    val titleResId: Int,
    val status: ValidationStatus = ValidationStatus.IDLE
)

enum class ValidationStatus {
    PASSED,
    FAILED,
    IDLE;

    val color: Color
        @Composable get() = when (this) {
            PASSED -> BaseTheme.palette.green200
            FAILED -> BaseTheme.palette.red400
            IDLE -> BaseTheme.palette.neutral400
        }
}
