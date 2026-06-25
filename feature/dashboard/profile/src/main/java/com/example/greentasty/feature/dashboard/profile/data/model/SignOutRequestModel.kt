package com.example.greentasty.feature.dashboard.profile.data.model

import kotlinx.serialization.Serializable


@Serializable
data class SignOutRequestModel(
    val refreshToken:String
)
