package com.example.greentasty.feature.auth.shared.components

import com.example.greentasty.core.common.constants.Strings

object AuthValidator {

    private val nameRegex = Regex("^[a-zA-Z\\-']{1,50}$")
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
}
