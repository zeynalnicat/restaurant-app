package com.example.register.ui

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.core.common.UiText
import com.example.register.domain.SignUpUseCase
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
        data class CaptchaAnswerChanged(val value: String) : Event

        data object OnCreateAccountClicked : Event
        data object OnLoginLinkClicked : Event
        data object RefreshCaptcha : Event
    }

    data class State(
        val firstName: String = "",
        val lastName: String = "",
        val email: String = "",
        val password: String = "",
        val confirmPassword: String = "",
        val firstNameError: Int? = null,
        val lastNameError: Int? = null,
        val emailError: UiText? = null,
        val passwordRules: List<PasswordValidationRule> = PasswordValidator.initialRules,
        val confirmPasswordStatus: ValidationStatus = ValidationStatus.IDLE,
        val isLoading: Boolean = false,
        val captchaId: String = "",
        val captchaImageBase64: String = "",
        val captchaAnswer: String = "",
        val captchaError: UiText? = null,
        val isCaptchaLoading: Boolean = false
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
                    confirmPasswordStatus == ValidationStatus.PASSED &&
                    captchaAnswer.isNotBlank() &&
                    captchaId.isNotBlank()
    }

    sealed interface Effect : UiEffect {
        data object NavigateToLogin : Effect
        data class NavigateToVerification(val email: String) : Effect
    }
}