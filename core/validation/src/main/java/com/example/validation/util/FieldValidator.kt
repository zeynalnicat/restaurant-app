package com.example.validation.util

import com.example.greentasty.core.common.constants.Strings

object FieldValidator {

    private const val MAX_NAME_LENGTH = 50
    private val nameRegex = Regex("^[\\p{L}\\-' .]+$")
    private val emailRegex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun validateFirstName(value: String): Int? =
        validateName(value, Strings.auth_validation_first_name_invalid)

    fun validateLastName(value: String): Int? =
        validateName(value, Strings.auth_validation_last_name_invalid)

    fun validateEmail(value: String): Int? {
        val trimmed = value.trim()
        return when {
            trimmed.isBlank() -> null
            emailRegex.matches(trimmed) -> null
            else -> Strings.auth_validation_email_invalid
        }
    }

    private fun validateName(value: String, invalidError: Int): Int? {
        val trimmed = value.trim()
        return when {
            trimmed.isBlank() -> null
            trimmed.length > MAX_NAME_LENGTH -> Strings.auth_validation_name_length
            !nameRegex.matches(trimmed) -> invalidError
            else -> null
        }
    }
}
