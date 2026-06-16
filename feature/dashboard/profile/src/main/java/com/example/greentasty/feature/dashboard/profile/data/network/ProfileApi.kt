package com.example.greentasty.feature.dashboard.profile.data.network

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.feature.dashboard.profile.data.model.ProfileResponseModel
import constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.post
import org.koin.core.annotation.Single


@Single
class ProfileApi(
    private val httpClient: HttpClient,
) {

    suspend fun getProfile(idToken:String): NetworkResponseModel<ProfileResponseModel> {
        return httpClient.get(ApiConstants.CURRENT_PROFILE){
            bearerAuth(idToken)
        }.body()

    }

    suspend fun changePassword(password: String) {
        httpClient.post("/change-password")
    }


    suspend fun saveAccountInfo(firstName: String, lastName: String, profileUri: String) {
        httpClient.post("/save-account-info")
    }
}
