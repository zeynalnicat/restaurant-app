package com.example.register.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.uikit.components.VerificationCodeComponent
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun VerifyRegistrationScreen(email: String) {
    val viewModel = koinViewModel<VerifyRegistrationViewModel> { parametersOf(email) }
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = LocalNavigation.current.navController

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is VerifyRegistrationContract.Effect.NavigateToLogin -> {
                    navController.navigate(AppRoute.Login) {
                        popUpTo(AppRoute.Register) { inclusive = true }
                    }
                }
            }
        }
    }

    VerificationCodeComponent(
        email = state.email,
        verificationCode = state.code,
        resendAfterSeconds = state.resendAfterSeconds,
        isContinueEnabled = state.isContinueEnabled,
        isResendEnabled = state.isResendEnabled,
        onCodeChanged = { viewModel.onIntent(VerifyRegistrationContract.Event.CodeChanged(it)) },
        onResendClick = { viewModel.onIntent(VerifyRegistrationContract.Event.OnResendClicked) },
        onContinueClick = { viewModel.onIntent(VerifyRegistrationContract.Event.OnContinueClicked) }
    )
}

@DefaultPreview
@Composable
fun VerifyRegistrationScreenPreview() {
    VerifyRegistrationScreen(email = "example@gmail.com")
}
