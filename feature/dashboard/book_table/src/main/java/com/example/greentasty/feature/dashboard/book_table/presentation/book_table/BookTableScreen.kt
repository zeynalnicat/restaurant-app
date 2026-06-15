package com.example.greentasty.feature.dashboard.book_table.presentation.book_table

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel

@Composable
fun BookTableScreen() {
    val viewModel = koinViewModel<BookTableViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    BookTableContent(
        state = state,
        postIntent = viewModel::onIntent
    )
}