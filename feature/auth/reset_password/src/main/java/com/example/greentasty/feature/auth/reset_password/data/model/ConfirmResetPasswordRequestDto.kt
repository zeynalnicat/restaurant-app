package com.example.greentasty.feature.auth.reset_password.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ConfirmResetPasswordRequestDto(
    val resetToken: String,
    val newPassword: String
)
