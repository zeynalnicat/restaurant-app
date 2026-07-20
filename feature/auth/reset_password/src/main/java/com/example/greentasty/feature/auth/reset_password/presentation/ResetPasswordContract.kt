package com.example.greentasty.feature.auth.reset_password.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface ResetPasswordContract {

    sealed interface Intent: UiIntent{

    }

    sealed interface Effect: UiEffect


    data class State(
        val isLoading: Boolean = false,
        val step: ResetPasswordStep = ResetPasswordStep.EnterEmail
    ): UiState
}