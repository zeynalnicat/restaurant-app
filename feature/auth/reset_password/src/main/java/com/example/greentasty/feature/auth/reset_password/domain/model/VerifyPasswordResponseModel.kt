package com.example.greentasty.feature.auth.reset_password.domain.model

data class VerifyPasswordResponseModel(

    val message: String,
    val resetToken: String,
    val resetTokenExpiresInMinutes: Int
)
