package com.example.register.ui

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.validation.model.PasswordStrength
import com.example.validation.model.PasswordValidationRule
import com.example.validation.util.PasswordValidator
import com.example.validation.model.ValidationStatus

sealed interface RegistrationContract {

    sealed interface Event : UiIntent {
        data class FirstNameChanged(val value: String) : Event
        data class LastNameChanged(val value: String) : Event
        data class EmailChanged(val value: String) : Event
        data class PasswordChanged(val value: String) : Event
        data class ConfirmPasswordChanged(val value: String) : Event
        data object OnLoginClicked : Event
    }

    data class State(
        val firstName: String = "",
        val lastName: String = "",
        val email: String = "",
        val password: String = "",
        val confirmPassword: String = "",
        val firstNameError: Int? = null,
        val lastNameError: Int? = null,
        val emailError: Int? = null,
        val emailServerError: Int? = null,
        val passwordRules: List<PasswordValidationRule> = PasswordValidator.initialRules,
        val confirmPasswordStatus: ValidationStatus = ValidationStatus.IDLE,
        val isLoading: Boolean = false
    ) : UiState {

        val passwordStrength: PasswordStrength?
            get() = PasswordValidator.getStrength(passwordRules)

        val isConfirmPasswordEnabled: Boolean
            get() = passwordStrength == PasswordStrength.Strong

        val isFormValid: Boolean
            get() = firstName.isNotBlank() &&
                    lastName.isNotBlank() &&
                    email.isNotBlank() &&
                    firstNameError == null &&
                    lastNameError == null &&
                    emailError == null &&
                    passwordStrength == PasswordStrength.Strong &&
                    confirmPasswordStatus == ValidationStatus.PASSED
    }

    sealed interface Effect : UiEffect {
        object NavigateToLogin : Effect
        data class ShowError(val message: String) : Effect
    }
}