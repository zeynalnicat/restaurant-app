package com.example.greentasty.feature.dashboard.home.presentation

import androidx.compose.runtime.Composable
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@Composable
fun HomeScreen() {

    val viewModel = koinViewModel<HomeViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    HomeContent(
        state = state,
        postIntent = viewModel::onIntent
    )

}