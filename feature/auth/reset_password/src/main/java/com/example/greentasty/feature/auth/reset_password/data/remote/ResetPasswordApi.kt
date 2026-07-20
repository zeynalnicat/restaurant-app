package com.example.greentasty.feature.auth.reset_password.data.remote

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.auth.reset_password.data.model.ConfirmResetPasswordRequestDto
import com.example.greentasty.feature.auth.reset_password.data.model.RequestResetResponseDto
import com.example.greentasty.feature.auth.reset_password.data.model.VerifyPasswordRequestDto
import com.example.greentasty.feature.auth.reset_password.data.model.VerifyPasswordResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single


@Single
class ResetPasswordApi(
    private val httpClient: HttpClient
) {

    suspend fun requestPasswordReset(
        email: String
    ): NetworkResult<RequestResetResponseDto> {
        return httpClient.post(ApiConstants.REQUEST_PASSWORD_RESET) {
            setBody(mapOf("email" to email))
        }.toResult()
    }

    suspend fun verifyCode(
        email: String,
        code: String
    ): NetworkResult<VerifyPasswordResponseDto> {
        return httpClient.post(ApiConstants.VERIFY_CODE) {
            setBody(VerifyPasswordRequestDto(email, code))
        }.toResult()
    }

    suspend fun resetPassword(
        resetToken: String,
        newPassword: String
    ): NetworkResult<Unit> {
        return httpClient.post(ApiConstants.RESET_PASSWORD) {
            setBody(ConfirmResetPasswordRequestDto(resetToken, newPassword))
        }.toResult()
    }
}
