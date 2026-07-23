package com.example.greentasty.core.common.model

enum class AuthProvider {
    GOOGLE,
    LOCAL
}


fun String?.toAuthProvider(): AuthProvider {
    return when (this?.uppercase()) {
        "GOOGLE" -> AuthProvider.GOOGLE
        else -> AuthProvider.LOCAL
    }

}