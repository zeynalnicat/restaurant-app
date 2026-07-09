package com.example.greentasty.feature.dashboard.shared.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.shared.data.mapper.toDto
import com.example.greentasty.feature.dashboard.shared.data.mapper.toModel
import com.example.greentasty.feature.dashboard.shared.data.network.FeedbackApi
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.repository.FeedbackRepository
import org.koin.core.annotation.Single

@Single
class FeedbackRepositoryImpl(
    private val feedbackApi: FeedbackApi,
) : BaseRepository(), FeedbackRepository {

    override suspend fun getFeedbackDetails(reservationId: String): Result<WaiterDetailsModel> {
        return safeResult {
            val response = feedbackApi.fetchFeedbackDetails(reservationId)
            val feedback =
                response.data ?: throw AppException.HttpException(code = 500, response.message)
            feedback.toModel()
        }
    }

    override suspend fun submitFeedback(
        reservationId: String,
        feedbacks: FeedbackRequestEntity,
    ): Result<Unit> {
        return safeResult {
            val response = feedbackApi.submitFeedback(
                reservationId,
                feedbacks.toDto()
            )

            if (response.statusCode !in 200..299) {
                throw AppException.HttpException(
                    code = response.statusCode,
                    errorBody = response.body.message
                )
            }
        }
    }

    override suspend fun getFeedback(reservationId: String): Result<List<FeedbackDetailModel>> {
        return safeResult {
            val response = feedbackApi.getFeedback(reservationId)
            val feedbacks =
                response.data ?: throw AppException.HttpException(code = 500, response.message)
            feedbacks.map { it.toModel() }
        }
    }

    override suspend fun updateFeedback(
        reservationId: String,
        feedbacks: FeedbackRequestEntity,
    ): Result<Unit> {
        return safeResult {
            val response = feedbackApi.updateFeedback(
                reservationId,
                feedbacks.toDto()
            )

            if (response.statusCode !in 200..299) {
                throw AppException.HttpException(
                    code = response.statusCode,
                    errorBody = response.body.message
                )
            }
        }
    }

    override suspend fun submitAnonymousFeedback(
        reservationId: String,
        token: String,
        feedbacks: FeedbackRequestEntity,
    ): Result<String?> {
        return safeResult {
            val response = feedbackApi.submitAnonymousFeedback(
                reservationId,
                token,
                feedbacks.toDto()
            )

            if (response.statusCode !in 200..299) {
                throw AppException.HttpException(
                    code = response.statusCode,
                    errorBody = response.body.message
                )
            }
            response.body.message
        }
    }
}
