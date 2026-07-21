package com.example.greentasty.feature.dashboard.profile.presentation

sealed class ChangeEmailStep {

    data object EnterEmail : ChangeEmailStep()
    data object EnterCode : ChangeEmailStep()
}