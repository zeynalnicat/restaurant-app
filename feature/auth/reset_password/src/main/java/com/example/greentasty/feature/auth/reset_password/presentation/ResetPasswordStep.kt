package com.example.greentasty.feature.auth.reset_password.presentation

sealed class ResetPasswordStep {

    object EnterEmail : ResetPasswordStep()
    object VerifyCode : ResetPasswordStep()
    object Confirm : ResetPasswordStep()
}