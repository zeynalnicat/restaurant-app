package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel


@Composable
fun ReservationsScreen() {
    val viewModel = koinViewModel<ReservationsViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    ReservationsContent(
        state = state,
        postIntent = viewModel::onIntent
    )
}