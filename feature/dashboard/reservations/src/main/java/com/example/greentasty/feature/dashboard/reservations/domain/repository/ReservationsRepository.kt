package com.example.greentasty.feature.dashboard.reservations.domain.repository

import com.example.greentasty.feature.dashboard.reservations.domain.model.AnonymousFeedbackQrModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType

interface ReservationsRepository {

    suspend fun getUserReservations(): Result<List<UserReservationModel>>

    suspend fun getWaiterReservations(
        date: String,
        timeSlotId: String? = null,
        tableId: String? = null,
        page: Int = 0,
        size: Int = 10
    ): Result<List<WaiterReservationModel>>

    suspend fun getAvailableTimes(): Result<List<TimeSlotModel>>

    suspend fun getTables(locationId: String): Result<List<TableModel>>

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

    suspend fun searchCustomers(query: String): Result<List<CustomerModel>>

    suspend fun createReservation(
        guestType: CustomerType,
        customerId: String? = null,
        tableId: String,
        timeSlotId: String,
        date: String,
        guests: Int,
    ): Result<WaiterReservationModel>

    suspend fun generateAnonymousFeedbackQr(reservationId: String): Result<AnonymousFeedbackQrModel>

    suspend fun cancelReservation(reservationId: String): Result<Unit>

    suspend fun editReservation(
        reservationId: String,
        date: String,
        timeSlotId: String,
        guestCount: Int,
    ):Result<UserReservationModel>
}
