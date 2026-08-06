package com.example.greentasty.feature.dashboard.profile.data.network.remote

import com.example.greentasty.core.common.ApiResponseWrapper
import com.example.greentasty.core.common.model.ApiError
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.database.SecureTokenStorage
import com.example.greentasty.core.network.clearTokens
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.profile.data.model.ProfileResponseModel
import com.example.greentasty.feature.dashboard.profile.data.model.RequestEmailChangeResponseDto
import com.example.greentasty.feature.dashboard.profile.data.model.SignOutRequestModel
import com.example.greentasty.feature.dashboard.profile.data.model.UpdatePasswordRequestModel
import com.example.greentasty.feature.dashboard.profile.data.model.UpdateProfileRequest
import com.example.greentasty.feature.dashboard.profile.data.model.VerifyEmailRequestDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.isSuccess
import org.koin.core.annotation.Single

@Single
class ProfileApi(
    private val httpClient: HttpClient,
    private val secureTokenStorage: SecureTokenStorage,
) {

    suspend fun getProfile(): NetworkResult<ProfileResponseModel> {
        return httpClient.get(ApiConstants.CURRENT_PROFILE) {
        }.toResult()

    }

    suspend fun changePassword(
        oldPassword: String,
        newPassword: String,
        confirmPassword: String
    ): ApiResponseWrapper<Unit> {
        val response = httpClient.put(ApiConstants.PROFILE_UPDATE_PASSWORD) {
            setBody(
                UpdatePasswordRequestModel(
                    oldPassword = oldPassword,
                    newPassword = newPassword,
                    confirmNewPassword = confirmPassword
                )
            )
        }

        return if (response.status.isSuccess()) {
            ApiResponseWrapper(
                statusCode = response.status.value,
                body = response.body()
            )

        } else {
            ApiResponseWrapper(
                statusCode = response.status.value,
                error = runCatching {
                    response.body<ApiError>()
                }.getOrNull()
            )
        }


    }


    suspend fun saveAccountInfo(
        firstName: String,
        lastName: String,
        profileBase64: String?
    ): ApiResponseWrapper<Unit> {
        val response = httpClient.put(ApiConstants.PROFILE_UPDATE_DETAIL) {
            setBody(
                UpdateProfileRequest(
                    firstName = firstName,
                    lastName = lastName,
                    imageBase64 = profileBase64
                )
            )
        }

        return if (response.status.isSuccess()) {
            ApiResponseWrapper(
                statusCode = response.status.value,
                body = response.body()
            )

        } else {
            ApiResponseWrapper(
                statusCode = response.status.value,
                error = runCatching {
                    response.body<ApiError>()
                }.getOrNull()
            )
        }

    }

    suspend fun signOut(): NetworkResult<Unit> {
        val refreshToken = secureTokenStorage.getRefreshToken() ?: ""
        val response = httpClient.post(ApiConstants.SIGN_OUT) {
            setBody(SignOutRequestModel(refreshToken))
        }

        httpClient.clearTokens()

        return response.toResult()
    }

    suspend fun requestEmailChange(
        email: String
    ): NetworkResult<RequestEmailChangeResponseDto> {
        return httpClient.put(ApiConstants.REQUEST_EMAIL_CHANGE) {
            setBody(
                mapOf(
                    "email" to email
                )
            )
        }.toResult()

    }

    suspend fun verifyEmailChange(
        email: String,
        code: String
    ): NetworkResult<Unit> {
        return httpClient.put(ApiConstants.VERIFY_EMAIL_CHANGE) {
            setBody(
                VerifyEmailRequestDto(
                    email = email,
                    code = code
                )
            )
        }.toResult()
    }


}