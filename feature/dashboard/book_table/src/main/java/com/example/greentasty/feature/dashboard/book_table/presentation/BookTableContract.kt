package com.example.greentasty.feature.dashboard.book_table.presentation

import UiEffect
import UiIntent
import UiState

sealed interface BookTableContract {


    sealed interface Intent : UiIntent

    sealed interface Effect : UiEffect

    data class State(
        val isLoading: Boolean = false
    ) : UiState
}