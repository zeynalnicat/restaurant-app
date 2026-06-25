package com.example.greentasty.feature.dashboard.reservations.domain.repository

import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationsModel

interface ReservationsRepository {

    suspend fun getReservations(): Result<List<UserReservationsModel>>

    suspend fun getAvailableTimes(): Result<List<TimeSlotModel>>

    suspend fun getTables(locationId: String): Result<List<TableModel>>
}
