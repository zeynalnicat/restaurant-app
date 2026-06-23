package com.example.greentasty.core.common

enum class AuthenticationRole {
    GUEST,
    WAITER,
    CUSTOMER,
    ADMIN
}

fun String?.toAuthenticationRole(): AuthenticationRole {
    return when (this?.uppercase()) {
        "WAITER"   -> AuthenticationRole.WAITER
        "CUSTOMER" -> AuthenticationRole.CUSTOMER
        "ADMIN"    -> AuthenticationRole.ADMIN
        else       -> AuthenticationRole.GUEST   // safest fallback
    }
}