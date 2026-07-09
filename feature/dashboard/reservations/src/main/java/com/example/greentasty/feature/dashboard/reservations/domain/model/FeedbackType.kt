package com.example.greentasty.feature.dashboard.reservations.domain.model

import com.example.greentasty.core.common.constants.Strings

enum class FeedbackType(val title: Int) {
    SERVICE_QUALITY(Strings.reservation_feedback_service),
    CUISINE_EXPERIENCE(Strings.reservation_feedback_cuisine)
}