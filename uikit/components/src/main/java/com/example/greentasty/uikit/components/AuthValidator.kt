package com.example.greentasty.feature.auth.shared.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.theme.BaseTheme


// TODO: ValidationType = PasswordStrength -> These two are basically the same idea. Needs an easier solution
object AuthValidator {

    private val nameRegex = Regex("^[a-zA-Z\\-' ]{1,50}$")
    private val emailRegex = Regex("^[\\w.]+@[\\w.]+\\.[a-z]{2,}$")

    fun validateName(value: String): Int? {
        return if (value.isEmpty() || nameRegex.matches(value)) null
        else if (value.length > 50) Strings.auth_validation_name_length
        else Strings.auth_validation_name_invalid
    }

    fun validateEmail(value: String): Int? {
        return if (value.isEmpty() || emailRegex.matches(value)) null
        else Strings.auth_validation_email_invalid
        }

    fun validateConfirmPassword(
        password: String,
        confirmPassword: String
    ): PasswordValidationRule {
        return when {
            confirmPassword.isEmpty() -> PasswordValidationRule(
                titleResId = Strings.auth_register_confirm_password_error,
                validationType = ValidationType.IDLE
            )
            confirmPassword == password -> PasswordValidationRule(
                titleResId = Strings.auth_register_confirm_password_error,
                validationType = ValidationType.STRONG
            )
            else -> PasswordValidationRule(
                titleResId = Strings.auth_register_confirm_password_error,
                validationType = ValidationType.WEAK
            )
        }
    }

    enum class ValidationType {
        STRONG, IDLE, WEAK;

        val color: Color
            @Composable get() = when (this) {
                STRONG -> BaseTheme.palette.green200
                IDLE -> BaseTheme.palette.neutral400
                WEAK -> BaseTheme.palette.red400
            }
    }

    data class PasswordValidationRule(
        val titleResId: Int,
        val validationType: ValidationType = ValidationType.IDLE,
    ) {
        companion object {
            val initialValidationList: List<PasswordValidationRule>
                get() = listOf(
                    PasswordValidationRule(Strings.auth_validation_password_uppercase),
                    PasswordValidationRule(Strings.auth_validation_password_lowercase),
                    PasswordValidationRule(Strings.auth_validation_password_number),
                    PasswordValidationRule(Strings.auth_validation_password_special_char),
                    PasswordValidationRule(Strings.auth_validation_password_length)
                )
        }
    }

    fun validatePassword(value: String): List<PasswordValidationRule> {
        if (value.isEmpty()) return PasswordValidationRule.initialValidationList

        return listOf(
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_uppercase,
                validationType = if (value.any { it.isUpperCase() }) ValidationType.STRONG else ValidationType.WEAK
            ),
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_lowercase,
                validationType = if (value.any { it.isLowerCase() }) ValidationType.STRONG else ValidationType.WEAK
            ),
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_number,
                validationType = if (value.any { it.isDigit() }) ValidationType.STRONG else ValidationType.WEAK
            ),
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_special_char,
                validationType = if (value.any { !it.isLetterOrDigit() }) ValidationType.STRONG else ValidationType.WEAK
            ),
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_length,
                validationType = if (value.length in 8..16) ValidationType.STRONG else ValidationType.WEAK
            )
        )
    }
}
