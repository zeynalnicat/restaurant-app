package com.example.greentasty.feature.auth.reset_password.data.model

import kotlinx.serialization.Serializable

@Serializable
data class VerifyPasswordRequestDto(
    val email: String,
    val code:String
)
