package com.example.greentasty.uikit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.shared.components.AuthValidator
import com.example.greentasty.uikit.foundation.constants.DefaultPreview

@Composable
fun PasswordValidationContent(validationList: List<AuthValidator.PasswordValidationRule>) {
    Column {
        validationList.forEach { item ->
            PasswordValidationItem(
                text = stringResource(item.titleResId),
                dotColor = item.validationType.color,
                textColor = item.validationType.color
            )
        }
    }
}


@DefaultPreview
@Composable
fun PasswordValidationContentPreview() {
    PasswordValidationContent(
        validationList = listOf(
            AuthValidator.PasswordValidationRule(
                titleResId = Strings.auth_validation_password_uppercase,
                validationType = AuthValidator.ValidationType.STRONG
            ),
            AuthValidator.PasswordValidationRule(
                titleResId = Strings.auth_validation_password_lowercase,
                validationType = AuthValidator.ValidationType.WEAK
            ),
            AuthValidator.PasswordValidationRule(
                titleResId = Strings.auth_validation_password_number,
                validationType = AuthValidator.ValidationType.IDLE
            ),
            AuthValidator.PasswordValidationRule(
                titleResId = Strings.auth_validation_password_special_char,
                validationType = AuthValidator.ValidationType.STRONG
            ),
            AuthValidator.PasswordValidationRule(
                titleResId = Strings.auth_validation_password_length,
                validationType = AuthValidator.ValidationType.WEAK
            )
        )
    )
}

