package com.example.greentasty.feature.dashboard.profile.presentation

import UiEffect
import UiIntent
import UiState

sealed interface ProfileContract {


    sealed interface Intent : UiIntent

    sealed interface Effect : UiEffect

    data class State(
        val firstName: String = "",
        val email: String = "",
        val lastName: String = "",
        val isLoading: Boolean = false
    ) : UiState {
        val fullName: String
            get() = "$firstName $lastName"

    }


}