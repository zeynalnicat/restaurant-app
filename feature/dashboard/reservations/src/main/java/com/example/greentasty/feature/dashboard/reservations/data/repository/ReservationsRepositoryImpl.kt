package com.example.greentasty.feature.dashboard.reservations.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toDto
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toModel
import com.example.greentasty.feature.dashboard.reservations.data.model.CreateReservationRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.EditReservationRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.network.ReservationsApi
import com.example.greentasty.feature.dashboard.reservations.domain.model.AnonymousFeedbackQrModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import org.koin.core.annotation.Single


@Single
class ReservationsRepositoryImpl(
    private val reservationsApi: ReservationsApi,
) : BaseRepository(), ReservationsRepository {


    override suspend fun getUserReservations(): Result<List<UserReservationModel>> {
        return safeResult {
            val response = reservationsApi.fetchUserReservations()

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
            val response = reservationsApi.fetchWaiterReservations(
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
            val response = reservationsApi.getAvailableTimes()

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
        feedbacks: FeedbackRequestEntity,
    ): Result<Unit> {
        return safeResult {
            reservationsApi.submitFeedback(
                reservationId,
                feedbacks.toDto()
            )

        }
    }

    override suspend fun getFeedback(reservationId: String): Result<List<FeedbackDetailModel>> {
        return safeResult {
            val response = reservationsApi.getFeedback(reservationId)
            val feedbacks =
                response.data ?: throw AppException.HttpException(code = 500, response.message)
            feedbacks.map { it.toModel() }
        }
    }

    override suspend fun updateFeedback(
        reservationId: String,
        feedbacks: FeedbackRequestEntity
    ): Result<Unit> {
        return safeResult {
            reservationsApi.updateFeedback(
                reservationId,
                feedbacks.toDto()

            )
        }
    }


    override suspend fun getTables(locationId: String): Result<List<TableModel>> {
        return safeResult {
            val response = reservationsApi.fetchTables(locationId)

            val tables = response.data ?: emptyList()

            tables.map { it.toModel() }
        }
    }

    override suspend fun searchCustomers(query: String): Result<List<CustomerModel>> {
        return safeResult {
            val response = reservationsApi.searchCustomers(query)
            response.data?.map { it.toModel() } ?: emptyList()
        }
    }

    override suspend fun createReservation(
        guestType: CustomerType,
        customerId: String?,
        tableId: String,
        timeSlotId: String,
        date: String,
        guests: Int,
    ): Result<WaiterReservationModel> {
        return safeResult {
            val response = reservationsApi.createReservation(
                CreateReservationRequestDto(
                    guestType = guestType.title,
                    customerId = customerId,
                    tableId = tableId,
                    timeSlotId = timeSlotId,
                    date = date,
                    guests = guests,
                )
            )
            response.data?.toModel()
                ?: throw AppException.HttpException(code = 500, response.message)
        }
    }

    override suspend fun generateAnonymousFeedbackQr(reservationId: String): Result<AnonymousFeedbackQrModel> {
        return safeResult {
            val response = reservationsApi.generateAnonymousFeedbackQr(reservationId)
            response.data?.toModel()
                ?: throw AppException.HttpException(code = 500, response.message)
        }
    }

    override suspend fun cancelReservation(reservationId: String): Result<Unit> {
         return safeResult {
             reservationsApi.cancelReservation(reservationId)
         }
    }

    override suspend fun editReservation(
        reservationId: String,
        date: String,
        timeSlotId: String,
        guestCount: Int
    ): Result<UserReservationModel> {
        return safeResult {
            val response = reservationsApi.editReservation(
                reservationId,
                EditReservationRequestDto(
                    date = date,
                    timeSlotId = timeSlotId,
                    guests = guestCount
                )
            )
            response.data?.toModel()
                ?: throw AppException.HttpException(code = 500, response.message)
        }
    }
}
