package com.example.validation.util

import com.example.greentasty.core.common.constants.Strings
import com.example.validation.model.PasswordStrength
import com.example.validation.model.PasswordValidationRule
import com.example.validation.model.ValidationStatus

object PasswordValidator {

    const val SPECIAL_CHARS = "!@#$%^&*()-_=+[]{}|;:',.<>?/"

    val initialRules: List<PasswordValidationRule>
        get() = listOf(
            PasswordValidationRule(Strings.auth_validation_password_uppercase),
            PasswordValidationRule(Strings.auth_validation_password_lowercase),
            PasswordValidationRule(Strings.auth_validation_password_number),
            PasswordValidationRule(Strings.auth_validation_password_special_char),
            PasswordValidationRule(Strings.auth_validation_password_length)
        )

    fun validate(password: String): List<PasswordValidationRule> {
        if (password.isEmpty()) return initialRules

        return listOf(
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_uppercase,
                status = password.any { it.isUpperCase() }.toStatus()
            ),
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_lowercase,
                status = password.any { it.isLowerCase() }.toStatus()
            ),
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_number,
                status = password.any { it.isDigit() }.toStatus()
            ),
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_special_char,
                status = password.any { it in SPECIAL_CHARS }.toStatus()
            ),
            PasswordValidationRule(
                titleResId = Strings.auth_validation_password_length,
                status = (password.length in 8..16).toStatus()
            )
        )
    }

    fun getStrength(rules: List<PasswordValidationRule>): PasswordStrength? {
        if (rules.all { it.status == ValidationStatus.IDLE }) return null
        return if (rules.all { it.status == ValidationStatus.PASSED }) {
            PasswordStrength.Strong
        } else {
            PasswordStrength.Weak
        }
    }

    fun validateConfirmPassword(
        password: String,
        confirmPassword: String
    ): ValidationStatus {
        return when {
            confirmPassword.isEmpty() -> ValidationStatus.IDLE
            confirmPassword == password -> ValidationStatus.PASSED
            else -> ValidationStatus.FAILED
        }
    }

    private fun Boolean.toStatus(): ValidationStatus {
        return if (this) ValidationStatus.PASSED else ValidationStatus.FAILED
    }
}
