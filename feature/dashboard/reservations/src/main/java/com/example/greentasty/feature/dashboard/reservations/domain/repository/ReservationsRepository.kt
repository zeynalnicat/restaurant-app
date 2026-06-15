package com.example.greentasty.feature.dashboard.reservations.domain.repository

import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel

interface ReservationsRepository {

    suspend fun getReservations():Result<List<ReservationsModel>>
}