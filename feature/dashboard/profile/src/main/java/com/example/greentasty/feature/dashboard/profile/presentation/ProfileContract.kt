package com.example.greentasty.feature.dashboard.profile.presentation

import UiEffect
import UiIntent
import UiState

sealed interface ProfileContract {


    sealed interface Intent:UiIntent

    sealed interface Effect: UiEffect

    data class State(
        val isLoading: Boolean = false
    ): UiState



}