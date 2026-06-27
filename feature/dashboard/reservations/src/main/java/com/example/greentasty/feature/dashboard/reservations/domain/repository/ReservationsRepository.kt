package com.example.greentasty.feature.dashboard.reservations.domain.repository

import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel

interface ReservationsRepository {

    suspend fun getReservations():Result<List<ReservationsModel>>

    suspend fun getFeedbackDetails(reservationId: String): Result<FeedbackModel>
}