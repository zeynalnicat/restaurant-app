package com.example.greentasty.feature.dashboard.cart.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel


@Composable
fun CartScreen() {

    val viewModel = koinViewModel<CartViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    CartContent(
        state = state,
        postIntent = viewModel::onIntent
    )

}