package com.example.greentasty.uikit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.constants.DefaultPreview


data class ValidationRule(
    val resId: Int,
    val isValid: ValidationType = ValidationType.IDLE
) {
    companion object {
        val mockValidationList: List<ValidationRule>
            get() = listOf(
                ValidationRule(
                    resId = Strings.auth_validation_password_uppercase,
                    isValid = ValidationType.IDLE
                ),
                ValidationRule(
                    resId = Strings.auth_validation_password_lowercase,
                    isValid = ValidationType.IDLE
                ),
                ValidationRule(
                    resId = Strings.auth_validation_password_number,
                    isValid = ValidationType.IDLE
                ),
                ValidationRule(
                    resId = Strings.auth_validation_password_special_char,
                    isValid = ValidationType.IDLE
                ),
                ValidationRule(
                    resId = Strings.auth_validation_password_length,
                    isValid = ValidationType.IDLE
                )
            )
    }
}

enum class ValidationType() {
    STRONG, IDLE, WEAK
}

@Composable
fun PasswordValidationContent(modifier: Modifier = Modifier) {
    Column {
        ValidationRule.mockValidationList.forEach { item ->
            _root_ide_package_.com.example.greentasty.feature.auth.shared.components.PasswordValidationItem(
                text = stringResource(item.resId),
                isValid = item.isValid == ValidationType.STRONG
            )
        }
    }
}


@DefaultPreview
@Composable
fun PasswordValidationContentPreview() {
    PasswordValidationContent()
}

