package com.example.greentasty.feature.dashboard.profile.domain.model

data class RequestEmailChangeModel(
    val message: String,
    val codeExpiresInMinutes: Int,
    val resendAfterSeconds: Int
)
