package com.example.greentasty.feature.dashboard.shared.domain.repository

import com.example.greentasty.feature.dashboard.shared.domain.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel

interface FeedbackRepository {

    suspend fun getFeedbackDetails(reservationId: String): Result<WaiterDetailsModel>

    suspend fun submitFeedback(
        reservationId: String,
        feedbacks: FeedbackRequestEntity
    ): Result<Unit>

    suspend fun getFeedback(reservationId: String): Result<List<FeedbackDetailModel>>

    suspend fun updateFeedback(
        reservationId: String,
        feedbacks: FeedbackRequestEntity
    ): Result<Unit>
    
    suspend fun submitAnonymousFeedback(
        reservationId: String,
        token: String,
        feedbacks: FeedbackRequestEntity
    ): Result<String?>
}
