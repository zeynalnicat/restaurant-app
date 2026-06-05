package com.example.greentasty.feature.dashboard.home.presentation

import UiEffect
import UiIntent
import UiState

sealed interface HomeContract {


    sealed interface Intent:UiIntent


    sealed interface Effect: UiEffect

    data class State(
        val isLoading: Boolean = false
    ) : UiState
}