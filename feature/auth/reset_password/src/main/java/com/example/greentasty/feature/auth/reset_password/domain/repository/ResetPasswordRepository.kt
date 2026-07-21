package com.example.greentasty.feature.auth.reset_password.domain.repository

import com.example.greentasty.feature.auth.reset_password.domain.model.RequestResetResponseModel
import com.example.greentasty.feature.auth.reset_password.domain.model.VerifyPasswordResponseModel

interface ResetPasswordRepository {

    suspend fun requestPasswordReset(email: String): Result<RequestResetResponseModel>

    suspend fun verifyCode(email: String, code: String): Result<VerifyPasswordResponseModel>

    suspend fun resetPassword(resetToken: String, newPassword: String): Result<Unit>


}