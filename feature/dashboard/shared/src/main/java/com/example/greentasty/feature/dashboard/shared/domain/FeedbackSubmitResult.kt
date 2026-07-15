package com.example.greentasty.feature.dashboard.shared.domain

sealed class FeedbackSubmitResult {
    object Accepted : FeedbackSubmitResult()
    data class Moderated(val suggestions: List<String>) : FeedbackSubmitResult()
}
