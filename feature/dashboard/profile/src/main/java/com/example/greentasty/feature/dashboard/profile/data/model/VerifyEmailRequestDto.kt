package com.example.greentasty.feature.dashboard.profile.data.model

import kotlinx.serialization.Serializable

@Serializable
data class VerifyEmailRequestDto(
    val email: String,
    val code: String

)
