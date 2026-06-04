package com.example.greentasty.feature.dashboard.profile.presentation

import UiEffect
import UiIntent
import UiState
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel

sealed interface ProfileContract {


    sealed interface Intent : UiIntent {


        data class FirstNameChanged(val firstName: String) : Intent
        data class LastNameChanged(val lastName: String) : Intent

        data object SaveProfile : Intent

        data class NewPasswordChanged(val password: String) : Intent
        data class ConfirmPasswordChanged(val password: String) : Intent
        data object SavePassword : Intent

    }


    sealed interface Effect : UiEffect

    data class State(
        val profile: ProfileModel = ProfileModel.EMPTY,
        val isLoading: Boolean = false,
        val newPassword: String = "",
        val newFirstName: String = "",
        val newLastName: String = "",
        val confirmPassword: String = "",
        val errorMessage: String = "",
    ) : UiState



}