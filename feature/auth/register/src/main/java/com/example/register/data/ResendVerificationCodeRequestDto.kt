package com.example.register.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ResendVerificationCodeRequestDto(
    @SerialName("email")
    val email: String
)
