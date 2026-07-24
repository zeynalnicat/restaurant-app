package com.example.register.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ResendVerificationCodeResponseDto(
    @SerialName("message")
    val message: String,
    @SerialName("resendAfterSeconds")
    val resendAfterSeconds: Int,
    @SerialName("codeExpiresInMinutes")
    val codeExpiresInMinutes: Int
)
