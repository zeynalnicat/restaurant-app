package com.example.greentasty.feature.dashboard.profile.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RequestEmailChangeResponseDto(
    @SerialName("message")
    val message: String? = null,
    @SerialName("codeExpiresInMinutes")
    val codeExpiresInMinutes: Int? = null,
    @SerialName("resendAfterSeconds")
    val resendAfterSeconds: Int? = null
) {
}

