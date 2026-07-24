package com.example.register.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CaptchaResponseDto(
    @SerialName("captchaId")
    val captchaId: String,
    @SerialName("imageBase64")
    val imageBase64: String
)
