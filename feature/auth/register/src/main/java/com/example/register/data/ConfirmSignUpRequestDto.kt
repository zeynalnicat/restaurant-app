package com.example.register.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConfirmSignUpRequestDto(
    @SerialName("email")
    val email: String,
    @SerialName("confirmationCode")
    val confirmationCode: String
)
