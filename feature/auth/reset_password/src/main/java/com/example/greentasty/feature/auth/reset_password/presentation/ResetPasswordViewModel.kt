package com.example.greentasty.feature.auth.reset_password.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.validation.util.PasswordValidator
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ResetPasswordViewModel(

): BaseViewModel<ResetPasswordContract.State, ResetPasswordContract.Intent, ResetPasswordContract.Effect>(
    ResetPasswordContract.State()
){
    override suspend fun handleIntent(intent: ResetPasswordContract.Intent) {
         when(intent){
             is ResetPasswordContract.Intent.EmailChanged -> {
                 setState {
                     copy(email = intent.email)
                 }
             }
             is ResetPasswordContract.Intent.VerificationCodeChanged -> {
                 setState {
                     copy(verificationCode = intent.verificationCode)
                 }
             }
             is ResetPasswordContract.Intent.NewPasswordChanged -> {
                 val rules = PasswordValidator.validate(intent.newPassword)
                 setState {
                     copy(
                         newPassword = intent.newPassword,
                         passwordRules = rules,
                         confirmPasswordStatus = PasswordValidator.validateConfirmPassword(
                             password = intent.newPassword,
                             confirmPassword = confirmPassword
                         )
                     )
                 }
             }
             is ResetPasswordContract.Intent.ConfirmPasswordChanged -> {
                 setState {
                     copy(
                         confirmPassword = intent.confirmPassword,
                         confirmPasswordStatus = PasswordValidator.validateConfirmPassword(
                             password = newPassword,
                             confirmPassword = intent.confirmPassword
                         )
                     )
                 }
             }
             is ResetPasswordContract.Intent.RequestResetLink -> {
                 setState {
                     copy(step = ResetPasswordStep.VerifyCode)
                 }
             }

             is ResetPasswordContract.Intent.VerifyCode -> {
                 setState {
                     copy(step = ResetPasswordStep.Confirm)
                 }
             }
             is ResetPasswordContract.Intent.Submit -> {

             }
             is ResetPasswordContract.Intent.StepChanged -> {
                 setState {
                     copy(step = intent.step)
                 }
             }
         }
    }

}