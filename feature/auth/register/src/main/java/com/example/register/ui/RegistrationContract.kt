package com.example.register.ui

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface RegistrationContract {

    sealed interface Event : UiIntent {
        data class FirstNameChanged(val value: String) : Event
        data class LastNameChanged(val value: String) : Event
        data class EmailChanged(val value: String) : Event
        data class PasswordChanged(val value: String) : Event
        data class ConfirmPasswordChanged(val value: String) : Event
        object TogglePasswordVisibility : Event
    }

    data class State(
        val firstName: String = "",
        val lastName: String = "",
        val email: String = "",
        val password: String = "",
        val confirmPassword: String = "",
        val errorMessage: String? = null,
        val isRegisterButtonEnabled: Boolean = false,
        val isPasswordVisible: Boolean = false,
        val firstNameError: Int? = null,
        val lastNameError: Int? = null,
        val emailError: Int? = null,
    ) : UiState {
        val isFormValid: Boolean
            get() = firstName.isNotBlank() &&
                    lastName.isNotBlank() &&
                    email.isNotBlank() &&
                    password.isNotBlank() &&
                    confirmPassword.isNotBlank() &&
                    password == confirmPassword &&
                    firstNameError == null &&
                    lastNameError == null &&
                    emailError == null
    }

    sealed interface Effect : UiEffect {
        object NavigateToLogin : Effect
        data class ShowError(val message: String) : Effect
    }
}