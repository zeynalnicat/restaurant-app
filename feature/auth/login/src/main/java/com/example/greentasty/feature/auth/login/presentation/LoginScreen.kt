package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel


@Composable
fun LoginScreen(){
    val viewModel = koinViewModel<LoginViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when (effect) {
                LoginContract.Effect.LoginError -> {}
                LoginContract.Effect.LoginSuccess -> {

                }
            }
        }
    }

    LoginContent(
        state = state,
        postIntent = viewModel::onIntent
    )
}