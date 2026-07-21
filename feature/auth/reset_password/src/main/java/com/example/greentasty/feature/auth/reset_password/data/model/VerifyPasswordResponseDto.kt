package com.example.greentasty.feature.auth.reset_password.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VerifyPasswordResponseDto(
    @SerialName("message")
    val message: String? = null,
    @SerialName("resetToken")
    val resetToken: String? = null,
    @SerialName("resetTokenExpiresInMinutes")
    val resetTokenExpiresInMinutes: Int? = null
)
