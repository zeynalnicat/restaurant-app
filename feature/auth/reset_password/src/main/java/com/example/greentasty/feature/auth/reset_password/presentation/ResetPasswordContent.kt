package com.example.greentasty.feature.auth.reset_password.presentation

import androidx.compose.runtime.Composable
import com.example.greentasty.feature.auth.reset_password.presentation.pages.ConfirmScreen
import com.example.greentasty.feature.auth.reset_password.presentation.pages.EnterEmailScreen
import com.example.greentasty.feature.auth.reset_password.presentation.pages.VerifyCodeScreen
import com.example.greentasty.uikit.components.providers.LocalNavigation


@Composable
fun ResetPasswordContent(
    state: ResetPasswordContract.State,
    postIntent: (ResetPasswordContract.Intent) -> Unit
) {

    val navigation = LocalNavigation.current

    when (state.step) {
        ResetPasswordStep.EnterEmail -> EnterEmailScreen(
            state = state,
            postIntent = postIntent
        )

        ResetPasswordStep.VerifyCode -> VerifyCodeScreen(
            state = state,
            postIntent = postIntent
        )

        ResetPasswordStep.Confirm -> ConfirmScreen(
            state = state,
            postIntent = postIntent
        )

    }


}
