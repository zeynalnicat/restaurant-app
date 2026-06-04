package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel


@Composable
fun LoginScreen(){
    val viewModel = koinViewModel<LoginViewModel>()
    val navController = LocalNavigation.current.navController
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LoginContent(
        state = state,
        postIntent = viewModel::onIntent,
        navigateHome = { navController.navigate(AppRoute.Home) }
    )
}