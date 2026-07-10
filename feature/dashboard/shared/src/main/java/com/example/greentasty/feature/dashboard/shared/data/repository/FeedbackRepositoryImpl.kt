package com.example.greentasty.feature.dashboard.shared.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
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
            when (val response = feedbackApi.fetchFeedbackDetails(reservationId)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message,
                    )
                }

                is NetworkResult.Success -> {
                    response.data.toModel()
                }
            }

        }
    }

    override suspend fun submitFeedback(
        feedbacks: FeedbackRequestEntity,
    ): Result<Unit> {
        return safeResult {
            when (val response = feedbackApi.submitFeedback(
                feedbacks.toDto()
            )) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message,
                    )
                }

                is NetworkResult.Success -> {
                    Unit
                }
            }

        }
    }

    override suspend fun getFeedback(reservationId: String): Result<FeedbackDetailModel> {
        return safeResult {
            when (val response = feedbackApi.getFeedback(reservationId)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message,
                    )
                }

                is NetworkResult.Success -> {
                    response.data.toModel()
                }
            }

        }
    }

    override suspend fun updateFeedback(
        feedbacks: FeedbackRequestEntity,
    ): Result<Unit> {
        return safeResult {
            when (val response = feedbackApi.updateFeedback(
                feedbacks.toDto()
            )) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message,
                    )
                }

                is NetworkResult.Success -> {
                    Unit
                }
            }


        }
    }

    override suspend fun submitAnonymousFeedback(
        reservationId: String,
        token: String,
        feedbacks: FeedbackRequestEntity,
    ): Result<Unit> {
        return safeResult {
            when (val response = feedbackApi.submitAnonymousFeedback(
                reservationId,
                token,
                feedbacks.toDto()
            )) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message,
                    )
                }

                is NetworkResult.Success -> {
                    Unit
                }
            }

        }
    }
}
