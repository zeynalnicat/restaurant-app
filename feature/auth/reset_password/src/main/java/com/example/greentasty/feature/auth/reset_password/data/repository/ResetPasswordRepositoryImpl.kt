package com.example.greentasty.feature.auth.reset_password.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.auth.reset_password.data.mapper.toModel
import com.example.greentasty.feature.auth.reset_password.data.remote.ResetPasswordApi
import com.example.greentasty.feature.auth.reset_password.domain.model.RequestResetResponseModel
import com.example.greentasty.feature.auth.reset_password.domain.model.VerifyPasswordResponseModel
import com.example.greentasty.feature.auth.reset_password.domain.repository.ResetPasswordRepository
import org.koin.core.annotation.Single

@Single
class ResetPasswordRepositoryImpl(
    private val resetPasswordApi: ResetPasswordApi
) : BaseRepository(), ResetPasswordRepository {
    override suspend fun requestPasswordReset(email: String): Result<RequestResetResponseModel> {
        return safeResult {
            when (val response = resetPasswordApi.requestPasswordReset(email)) {
                is NetworkResult.Success -> response.data.toModel()
                is NetworkResult.Failure -> throw AppException.HttpException(
                    code = response.statusCode ?: 500,
                    errorBody = response.message,
                )
            }
        }
    }

    override suspend fun verifyCode(
        email: String,
        code: String
    ): Result<VerifyPasswordResponseModel> {
        return safeResult {
            when(val response = resetPasswordApi.verifyCode(email, code)){
                is NetworkResult.Success -> response.data.toModel()
                is NetworkResult.Failure -> throw AppException.HttpException(
                    code = response.statusCode ?: 500,
                    errorBody = response.message,
                )
            }
        }

    }

    override suspend fun resetPassword(
        resetToken: String,
        newPassword: String
    ): Result<Unit> {
        return safeResult {
            when(val response = resetPasswordApi.resetPassword(resetToken, newPassword)){
                is NetworkResult.Success -> Unit
                is NetworkResult.Failure -> throw AppException.HttpException(
                    code = response.statusCode ?: 500,
                    errorBody = response.message,
                )
            }
        }
    }
}