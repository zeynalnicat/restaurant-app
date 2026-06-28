package com.example.greentasty.feature.dashboard.reservations.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.database.SecureTokenStorage
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toDto
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toModel
import com.example.greentasty.feature.dashboard.reservations.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.network.ReservationsApi
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Single


@Single
class ReservationsRepositoryImpl(
    private val reservationsApi: ReservationsApi,
    private val secureTokenStorage: SecureTokenStorage
) : BaseRepository(), ReservationsRepository {


    override suspend fun getUserReservations(): Result<List<UserReservationModel>> {
        return safeResult {
            val idToken = secureTokenStorage.getIdToken()
            val response = reservationsApi.fetchUserReservations(idToken ?: "")

            val reservations = response.data ?: emptyList()

            reservations.map { it.toModel() }
        }
    }

    override suspend fun getWaiterReservations(
        date: String,
        timeSlotId: String?,
        tableId: String?,
        page: Int,
        size: Int
    ): Result<List<WaiterReservationModel>> {
        return safeResult {
            val idToken = secureTokenStorage.getIdToken()
            val response = reservationsApi.fetchWaiterReservations(
                idToken = idToken ?: "",
                date = date,
                timeSlotId = timeSlotId,
                tableId = tableId,
                page = page,
                size = size
            )

            val reservations = response.data ?: emptyList()

            reservations.map { it.toModel() }
        }
    }

    override suspend fun getAvailableTimes(): Result<List<TimeSlotModel>> {
        return safeResult {
            val idToken = secureTokenStorage.getIdToken()
            val response = reservationsApi.getAvailableTimes(idToken ?: "")

            val timeSlots = response.data ?: emptyList()

            timeSlots.map { it.toModel() }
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


    override suspend fun getTables(locationId: String): Result<List<TableModel>> {
        return safeResult {
            val idToken = secureTokenStorage.getIdToken()
            val response = reservationsApi.fetchTables(locationId, idToken ?: "")

            val tables = response.data ?: emptyList()

            tables.map { it.toModel() }
        }
    }


}
