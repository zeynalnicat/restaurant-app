package com.example.greentasty.feature.dashboard.reservations.domain.repository

import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel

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
}
