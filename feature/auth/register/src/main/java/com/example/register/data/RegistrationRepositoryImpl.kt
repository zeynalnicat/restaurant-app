package com.example.register.data

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.BaseRepository
import com.example.register.domain.CaptchaModel
import com.example.register.domain.RegistrationRepository
import com.example.register.domain.ResendVerificationCodeResult
import org.koin.core.annotation.Single

@Single
class RegistrationRepositoryImpl(
    private val apiService: RegistrationApi
) : BaseRepository(), RegistrationRepository {

    override suspend fun getCaptcha(): Result<CaptchaModel> {
        return safeResult {
            when (val response = apiService.getCaptcha()) {
                is NetworkResult.Failure -> throw AppException.HttpException(
                    code = response.statusCode ?: 500,
                    errorBody = response.message,
                    identifier = response.identifier ?: response.code
                )
                is NetworkResult.Success -> CaptchaModel(
                    captchaId = response.data.captchaId,
                    imageBase64 = response.data.imageBase64
                )
            }
        }
    }

    override suspend fun signUp(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
        captchaId: String,
        captchaAnswer: String
    ): Result<Unit> {
        return safeResult {
            when (val response = apiService.signUp(
                firstName = firstName,
                lastName = lastName,
                email = email,
                password = password,
                captchaId = captchaId,
                captchaAnswer = captchaAnswer
            )) {
                is NetworkResult.Failure -> throw AppException.HttpException(
                    code = response.statusCode ?: 500,
                    errorBody = response.message,
                    identifier = response.identifier ?: response.code
                )
                is NetworkResult.Success<*> -> response.data
            }
        }
    }

    override suspend fun confirmSignUp(
        email: String,
        confirmationCode: String
    ): Result<Unit> {
        return safeResult {
            when (val response = apiService.confirmSignUp(email, confirmationCode)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500, errorBody = response.message)
                }
                is NetworkResult.Success<*> -> response.data
            }
        }
    }

    override suspend fun resendVerificationCode(email: String): Result<ResendVerificationCodeResult> {
        return safeResult {
            when (val response = apiService.resendVerificationCode(email)) {
                is NetworkResult.Failure -> throw AppException.HttpException(
                    code = response.statusCode ?: 500,
                    errorBody = response.message,
                    identifier = response.identifier
                )
                is NetworkResult.Success -> ResendVerificationCodeResult(
                    resendAfterSeconds = response.data.resendAfterSeconds
                )
            }
        }
    }

}