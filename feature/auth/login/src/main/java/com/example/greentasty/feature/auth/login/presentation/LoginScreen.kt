package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel


@Composable
fun LoginScreen(){
    val viewModel = koinViewModel<LoginViewModel>()
    val navController = LocalNavigation.current.navController
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when (effect) {
                LoginContract.Effect.LoginError -> {}
                LoginContract.Effect.LoginSuccess -> {
                     navController.navigate(AppRoute.Home()){
                         popUpTo(AppRoute.Login){inclusive = true}
                     }
                }
            }
        }
    }

    LoginContent(
        state = state,
        postIntent = viewModel::onIntent,
        navigateRegister = {
            navController.navigate(AppRoute.Register) {
                popUpTo(AppRoute.Login) { inclusive = true }
            }
        },
        navigateResetPassword = {
            navController.navigate(AppRoute.ResetPassword)
        }
    )
}