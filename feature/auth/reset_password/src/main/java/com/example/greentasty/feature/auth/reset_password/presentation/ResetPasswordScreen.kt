package com.example.greentasty.feature.auth.reset_password.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel

@Composable
fun ResetPasswordScreen() {

    val viewModel = koinViewModel<ResetPasswordViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    ResetPasswordContent(state = state, postIntent = viewModel::onIntent)
}