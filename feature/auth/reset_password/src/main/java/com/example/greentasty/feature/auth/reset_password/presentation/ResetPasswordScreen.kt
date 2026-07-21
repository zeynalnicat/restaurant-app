package com.example.greentasty.feature.auth.reset_password.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel

@Composable
fun ResetPasswordScreen() {

    val viewModel = koinViewModel<ResetPasswordViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val navigation = LocalNavigation.current.navController

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect {
            when (it) {
                is ResetPasswordContract.Effect.NavigateToLogin -> {
                    navigation.navigate(AppRoute.Login){
                        popUpTo(AppRoute.Login){
                            inclusive = true
                        }
                    }
                }
            }
        }
    }

    ResetPasswordContent(state = state, postIntent = viewModel::onIntent)
}