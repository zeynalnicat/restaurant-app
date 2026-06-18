package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface CartContract {

    sealed interface Intent: UiIntent{

    }


    sealed interface Effect: UiEffect{

    }

    data class State(
        val isLoading: Boolean = false,
    ): UiState

}