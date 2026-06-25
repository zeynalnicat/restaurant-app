package com.example.greentasty.feature.dashboard.profile.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.validation.ProfileValidation
import com.example.validation.model.PasswordStrength
import com.example.validation.model.PasswordValidationRule
import com.example.validation.model.ValidationStatus
import com.example.validation.util.PasswordValidator

sealed interface ProfileContract {


    sealed interface Intent : UiIntent {

        data object GetProfile: Intent

        data class OldPasswordChanged(val password: String) : Intent
        data class FirstNameChanged(val firstName: String) : Intent
        data class LastNameChanged(val lastName: String) : Intent
        data class NewPasswordChanged(val password: String) : Intent
        data class ConfirmPasswordChanged(val password: String) : Intent

        data class ChangeProfileImg(val profileUri: String) : Intent

        data object SignOut: Intent

        data object SavePassword : Intent
        data object SaveProfile : Intent
    }

    sealed interface Effect : UiEffect {
        data object NavigateToLogin : Effect
    }

    data class State(
        val profile: ProfileModel = ProfileModel.EMPTY,
        val isLoading: Boolean = false,
        val oldPassword: String = "",
        val newPassword: String = "",
        val newFirstName: String = "",
        val newProfileUri: String? = null,
        val passwordRules: List<PasswordValidationRule> = PasswordValidator.initialRules,
        val confirmPasswordStatus: ValidationStatus = ValidationStatus.IDLE,
        val newLastName: String = "",
        val confirmPassword: String = "",
        val errorMessage: String = "",
    ) : UiState {

        val passwordStrength: PasswordStrength?
            get() = PasswordValidator.getStrength(passwordRules)

        val firstNameFieldError =
            if (newFirstName.isNotBlank() && !ProfileValidation.isValidName(newFirstName)) AppErrors.FIRST_NAME_FIELD_ERROR else ""

        val lastNameFieldError =
            if (newLastName.isNotBlank() && !ProfileValidation.isValidName(newLastName)) AppErrors.LAST_NAME_FIELD_ERROR else ""
    }


}