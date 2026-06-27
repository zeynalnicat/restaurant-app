package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
enum class FeedbackTypeDto {
    @SerialName("SERVICE_QUALITY")
    SERVICE_QUALITY,

    @SerialName("CUISINE_EXPERIENCE")
    CUISINE_EXPERIENCE,

}
