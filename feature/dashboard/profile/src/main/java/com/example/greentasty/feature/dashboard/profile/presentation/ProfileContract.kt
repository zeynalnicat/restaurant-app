package com.example.greentasty.feature.dashboard.profile.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface ProfileContract {


    sealed interface Intent: UiIntent

    sealed interface Effect: UiEffect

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