package com.example.greentasty.feature.auth.reset_password.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.validation.model.PasswordStrength
import com.example.validation.model.PasswordValidationRule
import com.example.validation.model.ValidationStatus
import com.example.validation.util.PasswordValidator

sealed interface ResetPasswordContract {

    sealed interface Intent: UiIntent{

        data class EmailChanged(val email:String): Intent
        data class VerificationCodeChanged(val verificationCode:String): Intent
        data class NewPasswordChanged(val newPassword:String): Intent
        data class ConfirmPasswordChanged(val confirmPassword:String): Intent

        data object RequestResetLink: Intent

        data object VerifyCode: Intent

        data class StepChanged(val step: ResetPasswordStep): Intent

        object Submit: Intent


    }

    sealed interface Effect: UiEffect{
        data object NavigateToLogin: Effect
    }


    data class State(
        val email:String = "",
        val verificationCode:String = "",
        val newPassword:String = "",
        val confirmPassword:String = "",
        val emailError:Int? = null,
        val resendAfterSeconds: Int = 0,
        val resetToken:String = "",
        val step: ResetPasswordStep = ResetPasswordStep.EnterEmail,
        val passwordRules: List<PasswordValidationRule> = PasswordValidator.initialRules,
        val confirmPasswordStatus: ValidationStatus = ValidationStatus.IDLE,
    ): UiState{
        val passwordStrength: PasswordStrength?
            get() = PasswordValidator.getStrength(passwordRules)

        val isConfirmPasswordEnabled: Boolean
            get() = (passwordStrength == PasswordStrength.Strong) && (confirmPasswordStatus == ValidationStatus.PASSED)

        val isContinueEnabled: Boolean get() = verificationCode.isNotBlank()
        val isResendEnabled: Boolean get() = resendAfterSeconds == 0
    }
}