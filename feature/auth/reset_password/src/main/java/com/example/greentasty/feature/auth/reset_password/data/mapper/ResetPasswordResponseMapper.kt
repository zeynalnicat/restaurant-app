package com.example.greentasty.feature.auth.reset_password.data.mapper

import com.example.greentasty.feature.auth.reset_password.data.model.RequestResetResponseDto
import com.example.greentasty.feature.auth.reset_password.data.model.VerifyPasswordResponseDto
import com.example.greentasty.feature.auth.reset_password.domain.model.RequestResetResponseModel
import com.example.greentasty.feature.auth.reset_password.domain.model.VerifyPasswordResponseModel


fun RequestResetResponseDto.toModel(): RequestResetResponseModel = RequestResetResponseModel(
    message = message ?: "",
    codeExpiresInMinutes = codeExpiresInMinutes ?: 0,
    resendAfterSeconds = resendAfterSeconds ?: 0
)

fun VerifyPasswordResponseDto.toModel(): VerifyPasswordResponseModel = VerifyPasswordResponseModel(
    message = message ?: "",
    resetToken = resetToken ?: "",
    resetTokenExpiresInMinutes = resetTokenExpiresInMinutes ?: 0
)