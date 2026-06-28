package com.example.greentasty.feature.dashboard.reservations.domain.repository

import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel

interface ReservationsRepository {

    suspend fun getReservations(): Result<List<ReservationsModel>>

    suspend fun getFeedbackDetails(reservationId: String): Result<WaiterDetailsModel>

    suspend fun submitFeedback(
        reservationId: String,
        type: FeedbackType,
        description: String,
        rating: Double
    ): Result<Unit>

    suspend fun getFeedback(reservationId: String): Result<FeedbackDetailModel>

    suspend fun updateFeedback(
        reservationId: String,
        type: FeedbackType,
        description: String,
        rating: Double
    ): Result<Unit>
}
