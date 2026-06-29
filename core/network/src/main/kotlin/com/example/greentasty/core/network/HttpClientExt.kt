package com.example.greentasty.core.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.auth.authProviders
import io.ktor.client.plugins.auth.providers.BearerAuthProvider

fun HttpClient.clearTokens() {
    authProviders.filterIsInstance<BearerAuthProvider>().forEach { it.clearToken() }
}
