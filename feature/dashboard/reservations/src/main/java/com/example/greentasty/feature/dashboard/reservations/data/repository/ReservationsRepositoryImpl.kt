package com.example.greentasty.feature.dashboard.reservations.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toModel
import com.example.greentasty.feature.dashboard.reservations.data.network.ReservationsApi
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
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

    override suspend fun getFeedbackDetails(reservationId: String): Result<FeedbackModel> {
        return safeResult {
            val response = reservationsApi.fetchFeedbackDetails(reservationId)
            val feedback =
                response.data ?: throw AppException.HttpException(code = 500, response.message)
            feedback.toModel()
        }
    }


}