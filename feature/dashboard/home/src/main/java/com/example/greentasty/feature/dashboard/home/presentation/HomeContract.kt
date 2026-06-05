package com.example.greentasty.feature.dashboard.home.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface HomeContract {


    sealed interface Intent: UiIntent


    sealed interface Effect: UiEffect

    data class State(
        val isLoading: Boolean = false
    ) : UiState
}