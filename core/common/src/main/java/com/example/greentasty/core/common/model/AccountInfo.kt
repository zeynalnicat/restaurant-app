package com.example.greentasty.core.common.model

import com.example.greentasty.core.common.AuthenticationRole

data class AccountInfo(
    val token: String,
    val role: AuthenticationRole,
    val authProvider: AuthProvider,

    )
