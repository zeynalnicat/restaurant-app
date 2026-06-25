package com.example.greentasty.core.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RefreshTokenResponseModel(
    @SerialName("idToken")
    val idToken: String? = null
)