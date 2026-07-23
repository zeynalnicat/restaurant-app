package com.example.greentasty.feature.auth.login.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class LoginResponseModel(
    @SerialName("username")
    val username: String? = null,
    @SerialName("accessToken")
    val accessToken: String? = null,
    @SerialName("idToken")
    val idToken: String? = null,
    @SerialName("refreshToken")
    val refreshToken: String? = null,
    @SerialName("role")
    val role: String? = null,
    @SerialName("locationId")
    val locationId: String? = null,
    @SerialName("locationAddress")
    val locationAddress: String? = null,
    @SerialName("authProvider")
    val authProvider:String? = null,

)
