package com.example.greentasty.ui

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface RootContract {


    sealed interface Intent: UiIntent{
    }

    sealed interface Effect: UiEffect


    data class State(
        val isAuthorized: Boolean = false,
        val isChecking: Boolean = true,
        val isLoading: Boolean = false
    ): UiState
}
