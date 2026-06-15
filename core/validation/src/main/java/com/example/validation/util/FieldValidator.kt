package com.example.validation.util

import com.example.greentasty.core.common.constants.Strings

object FieldValidator {

    private val nameRegex = Regex("^[a-zA-Z\\-' ]{1,50}$")
    private val emailRegex = Regex("^[\\w.]+@[\\w.]+\\.[a-z]{2,}$")

    fun validateFirstName(value: String): Int? {
        return when {
            value.isEmpty() -> null
            value.length > 50 -> Strings.auth_validation_name_length
            !nameRegex.matches(value) -> Strings.auth_validation_first_name_invalid
            else -> null
        }
    }

    fun validateLastName(value: String): Int? {
        return when {
            value.isEmpty() -> null
            value.length > 50 -> Strings.auth_validation_name_length
            !nameRegex.matches(value) -> Strings.auth_validation_last_name_invalid
            else -> null
        }
    }

    fun validateEmail(value: String): Int? {
        return when {
            value.isEmpty() -> null
            emailRegex.matches(value) -> null
            else -> Strings.auth_validation_email_invalid
        }
    }
}
