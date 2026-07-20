package com.example.greentasty.feature.dashboard.profile.data.mapper

import com.example.greentasty.feature.dashboard.profile.data.model.RequestEmailChangeResponseDto
import com.example.greentasty.feature.dashboard.profile.domain.model.RequestEmailChangeModel

fun RequestEmailChangeResponseDto.toModel(): RequestEmailChangeModel = RequestEmailChangeModel(
    message = message ?: "",
    codeExpiresInMinutes = codeExpiresInMinutes ?: 0,
    resendAfterSeconds = resendAfterSeconds ?: 0
)