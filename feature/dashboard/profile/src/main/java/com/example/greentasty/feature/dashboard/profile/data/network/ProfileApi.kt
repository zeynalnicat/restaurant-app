package com.example.greentasty.feature.dashboard.profile.data.network

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import org.koin.core.annotation.Single


@Single
class ProfileApi(
    private val httpClient: HttpClient,
) {

    suspend fun getProfile() {
        httpClient.get("/profile")
    }

    suspend fun changePassword(password: String) {
        httpClient.post("/change-password")
    }


    suspend fun saveAccountInfo(firstName: String, lastName: String, profileUri: String) {
        httpClient.post("/save-account-info")
    }
}
