package com.example.greentasty.feature.auth.reset_password.presentation.pages

import androidx.compose.runtime.Composable
import com.example.greentasty.feature.auth.reset_password.presentation.ResetPasswordContract
import com.example.greentasty.uikit.components.VerificationCodeComponent
import com.example.greentasty.uikit.foundation.constants.DefaultPreview


@Composable
fun VerifyCodeScreen(
    state: ResetPasswordContract.State,
    postIntent: (ResetPasswordContract.Intent) -> Unit
) {
    VerificationCodeComponent(
        email = state.email,
        verificationCode = state.verificationCode,
        resendAfterSeconds = state.resendAfterSeconds,
        isContinueEnabled = state.isContinueEnabled,
        isResendEnabled = state.isResendEnabled,
        onCodeChanged = { postIntent(ResetPasswordContract.Intent.VerificationCodeChanged(it)) },
        onResendClick = { postIntent(ResetPasswordContract.Intent.RequestResetLink) },
        onContinueClick = { postIntent(ResetPasswordContract.Intent.VerifyCode) }
    )
}


@DefaultPreview
@Composable
private fun VerifyCodeScreenPreview() {
    VerifyCodeScreen(
        state = ResetPasswordContract.State(
            email = "example@mail.com",
            resendAfterSeconds = 30
        ),
        postIntent = {}
    )
}

@DefaultPreview
@Composable
private fun VerifyCodeScreenResendEnabledPreview() {
    VerifyCodeScreen(
        state = ResetPasswordContract.State(
            email = "example@mail.com",
            resendAfterSeconds = 0
        ),
        postIntent = {}
    )
}
