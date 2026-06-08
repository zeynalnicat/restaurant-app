package com.example.register.ui

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.shared.components.AuthValidator
import com.example.greentasty.feature.auth.shared.components.PasswordStrength

sealed interface RegistrationContract {

    sealed interface Event : UiIntent {
        data class FirstNameChanged(val value: String) : Event
        data class LastNameChanged(val value: String) : Event
        data class EmailChanged(val value: String) : Event
        data class PasswordChanged(val value: String) : Event
        data class ConfirmPasswordChanged(val value: String) : Event
        object OnLoginClicked : Event
    }

    data class State(
        val firstName: String = "",
        val lastName: String = "",
        val email: String = "",
        val password: String = "",
        val confirmPassword: String = "",
        val errorMessage: String? = null,
        val isRegisterButtonEnabled: Boolean = false,
        val firstNameError: Int? = null,
        val lastNameError: Int? = null,
        val emailError: Int? = null,
        val passwordError: Int? = null,
        val emailServerError: Int? = null,
        val passwordValidationList: List<AuthValidator.PasswordValidationRule> = AuthValidator.PasswordValidationRule.initialValidationList,
        val confirmPasswordValidation: AuthValidator.PasswordValidationRule = AuthValidator.PasswordValidationRule(titleResId = Strings.auth_register_confirm_password_error),
        val isLoading: Boolean = false
    ) : UiState {

        val passwordStrength: PasswordStrength?
            get() {
                if (passwordValidationList.all { it.validationType == AuthValidator.ValidationType.IDLE })
                    return null
                return if (passwordValidationList.all { it.validationType == AuthValidator.ValidationType.STRONG })
                    PasswordStrength.STRONG
                else
                    PasswordStrength.WEAK
            }

        val isConfirmPasswordEnabled: Boolean
            get() = passwordStrength == PasswordStrength.STRONG

        val isFormValid: Boolean
            get() = firstName.isNotBlank() &&
                    lastName.isNotBlank() &&
                    email.isNotBlank() &&
                    password.isNotBlank() &&
                    confirmPassword.isNotBlank() &&
                    firstNameError == null &&
                    lastNameError == null &&
                    emailError == null &&
                    password == confirmPassword &&
                    passwordStrength == PasswordStrength.STRONG

    }

    sealed interface Effect : UiEffect {
        object NavigateToLogin : Effect
        data class ShowError(val message: String) : Effect
    }
}