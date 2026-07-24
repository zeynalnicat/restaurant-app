package com.example.register.data

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Single
class RegistrationApi(
    @Named("authClient")
    private val httpClient: HttpClient
) {

    suspend fun signUp(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): NetworkResult<Unit> {
        val response = httpClient.post(ApiConstants.REGISTER) {
            setBody(
                RegistrationRequestDto(
                    firstName = firstName,
                    lastName = lastName,
                    email = email,
                    password = password
                )
            )
        }

        return response.toResult<Unit>()
    }

    suspend fun confirmSignUp(
        email: String,
        confirmationCode: String
    ): NetworkResult<Unit> {
        val response = httpClient.post(ApiConstants.CONFIRM_SIGN_UP) {
            setBody(
                ConfirmSignUpRequestDto(
                    email = email,
                    confirmationCode = confirmationCode
                )
            )
        }
        return response.toResult<Unit>()
    }

    suspend fun resendVerificationCode(email: String): NetworkResult<ResendVerificationCodeResponseDto> {
        val response = httpClient.post(ApiConstants.RESEND_VERIFICATION_CODE) {
            setBody(ResendVerificationCodeRequestDto(email = email))
        }
        return response.toResult<ResendVerificationCodeResponseDto>()
    }
}