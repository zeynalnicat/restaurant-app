package com.example.greentasty.feature.auth.reset_password.domain.model

data class RequestResetResponseModel(
    val message: String,
    val codeExpiresInMinutes: Int,
    val resendAfterSeconds: Int
)
