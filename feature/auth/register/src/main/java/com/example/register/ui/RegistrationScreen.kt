package com.example.register.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import org.koin.androidx.compose.koinViewModel

@Composable
fun RegistrationScreen() {
    val viewModel = koinViewModel<RegisterViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = LocalNavigation.current.navController

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is RegistrationContract.Effect.NavigateToLogin -> {
                    navController.navigate(AppRoute.Login) {
                        popUpTo(AppRoute.Register) { inclusive = true }
                    }
                }

                is RegistrationContract.Effect.NavigateToVerification -> {
                    navController.navigate(AppRoute.VerifyEmail(email = effect.email)) {
                        popUpTo(AppRoute.Register)
                    }
                }
            }
        }
    }

    RegistrationContent(state = state, handleIntent = viewModel::onIntent)

}

@DefaultPreview
@Composable
fun RegistrationScreenPreview() {
    RegistrationScreen()
}