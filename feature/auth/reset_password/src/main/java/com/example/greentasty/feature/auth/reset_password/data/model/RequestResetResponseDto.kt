package com.example.greentasty.feature.auth.reset_password.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RequestResetResponseDto(
    @SerialName("message")
    val message: String? = null,
    @SerialName("codeExpiresInMinutes")
    val codeExpiresInMinutes: Int? = null,
    @SerialName("resendAfterSeconds")
    val resendAfterSeconds: Int? = null,

)
{
}