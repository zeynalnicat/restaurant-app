package com.example.register.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.greentasty.uikit.components.VerificationCodeComponent
import com.example.greentasty.uikit.foundation.constants.DefaultPreview

@Composable
fun VerifyRegistrationScreen() {

    VerificationCodeComponent(
        email = "example@gmail.com",
        verificationCode = "12aa21",
        resendAfterSeconds = 2,
        onCodeChanged = {},
        onResendClick = {},
        onContinueClick = {}

    )
}

@DefaultPreview
@Composable
fun VerifyRegistrationScreenPreview() {
    VerifyRegistrationScreen()
}