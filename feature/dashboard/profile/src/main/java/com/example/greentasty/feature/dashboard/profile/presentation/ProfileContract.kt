package com.example.greentasty.feature.dashboard.profile.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.dashboard.profile.domain.model.LanguageType
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.uikit.foundation.constants.ThemeMode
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

        data class ChangeThemeMode(val themeMode: ThemeMode) : Intent

        data class LanguageChanged(val language: LanguageType) : Intent

        data object GetSelectedTheme: Intent

        data object GetSelectedLanguage: Intent

        data class ChangeEmail(val email:String):Intent

        data class ChangeCode(val code:String):Intent


        data class EnterStep(val step:ChangeEmailStep):Intent

        data object RequestEmailChange: Intent

        data object SubmitEmailChange:Intent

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
        val firstNameError: UiText = "".ui(),
        val lastNameError: UiText = "".ui(),
        val confirmPassword: String = "",
        val errorMessage: UiText = "".ui(),
        val selectedLanguage: LanguageType = LanguageType.ENGLISH,
        val themeMode: ThemeMode = ThemeMode.LIGHT,
        val newEmail:String = "",
        val code:String = "",
        val resendAfterSeconds:Int = 0,
        val step: ChangeEmailStep = ChangeEmailStep.EnterEmail,
        val changeEmailError: Int? = null

    ) : UiState {

        val passwordStrength: PasswordStrength?
            get() = PasswordValidator.getStrength(passwordRules)


    }


}