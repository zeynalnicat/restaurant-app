package com.example.greentasty.core.database

import com.example.greentasty.core.common.AuthenticationRole

data class Session(
    val token: String,
    val role: AuthenticationRole,
    val waiterUsername: String,
    val waiterLocationId: String,
    val locationAddress: String,
    val isAuthorized: Boolean,
    val authProvider:String?,
)
