package com.example.greentasty.feature.dashboard.book_table.domain
import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.LocationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel

interface BookTableRepository {

    suspend fun fetchRestaurantLocations(): Result<List<LocationModel>>

    suspend fun searchAvailableTables(
        locationId: String?,
        date: String,
        time: String,
        guests: Int?
    ): Result<List<TableModel>>

    suspend fun makeReservation(
        tableId: String,
        timeSlotId: String,
        locationId: String,
        date: String,
        guests: Int
    ): Result<ConfirmedReservationModel>

    suspend fun cancelReservation(reservationId: String): Result<Unit>

    suspend fun editReservation(
        reservationId: String,
        timeSlotId: String,
        date: String,
        guests: Int
    ):Result<ConfirmedReservationModel>
}
