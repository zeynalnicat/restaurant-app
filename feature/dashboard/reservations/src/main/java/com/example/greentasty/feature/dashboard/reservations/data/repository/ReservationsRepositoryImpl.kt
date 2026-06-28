package com.example.greentasty.feature.dashboard.reservations.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toDto
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toModel
import com.example.greentasty.feature.dashboard.reservations.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.network.ReservationsApi
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Single


@Single
class ReservationsRepositoryImpl(
    private val reservationsApi: ReservationsApi,
) : BaseRepository(), ReservationsRepository {


    override suspend fun getReservations(): Result<List<ReservationsModel>> {
        return safeResult {
            val response = reservationsApi.fetchReservations()

            val reservations =
                response.data ?: throw AppException.HttpException(code = 500, response.message)

            reservations.map { it.toModel() }
        }
    }

    override suspend fun getFeedbackDetails(reservationId: String): Result<WaiterDetailsModel> {
        return safeResult {
            val response = reservationsApi.fetchFeedbackDetails(reservationId)
            val feedback =
                response.data ?: throw AppException.HttpException(code = 500, response.message)
            feedback.toModel()
        }
    }

    override suspend fun submitFeedback(
        reservationId: String,
        type: FeedbackType,
        description: String,
        rating: Double
    ): Result<Unit> {
        return safeResult {
            reservationsApi.submitFeedback(
                reservationId,
                SubmitFeedbackRequestDto(
                    type = type.toDto(),
                    description = description,
                    rating = rating
                )
            )

        }
    }

    override suspend fun getFeedback(reservationId: String): Result<FeedbackDetailModel> {
        return safeResult {
            val response = reservationsApi.getFeedback(reservationId)
            val feedback =
                response.data ?: throw AppException.HttpException(code = 500, response.message)
            feedback.toModel()
        }
    }

    override suspend fun updateFeedback(
        reservationId: String,
        type: FeedbackType,
        description: String,
        rating: Double
    ): Result<Unit> {
        return safeResult {
            reservationsApi.updateFeedback(
                reservationId,
                SubmitFeedbackRequestDto(
                    type = type.toDto(),
                    description = description,
                    rating = rating
                )
            )
        }
    }


}