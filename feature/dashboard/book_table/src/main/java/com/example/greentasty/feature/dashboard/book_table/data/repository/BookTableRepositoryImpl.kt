package com.example.greentasty.feature.dashboard.book_table.data.repository

import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.util.DateTimeUtils
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.book_table.data.mapper.toModel
import com.example.greentasty.feature.dashboard.book_table.data.remote.BookTableApi
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.AvailableTablesRequest
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.EditReservationRequest
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.MakeReservationRequest
import com.example.greentasty.feature.dashboard.book_table.domain.BookTableRepository
import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.LocationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import org.koin.core.annotation.Single

@Single
class BookTableRepositoryImpl(
    private val apiService: BookTableApi
) : BaseRepository(), BookTableRepository {

    override suspend fun fetchRestaurantLocations(): Result<List<LocationModel>> {
        return safeResult {
            apiService.fetchRestaurantLocations().data?.map { it.toModel() } ?: emptyList()
        }
    }

    override suspend fun searchAvailableTables(
        locationId: String?,
        date: String,
        time: String,
        guests: Int?
    ): Result<List<TableModel>> {
        return safeResult {
            val isoTime = DateTimeUtils.formatToIsoTime(time)
            val request = AvailableTablesRequest(
                locationId = locationId,
                date = date,
                time = isoTime,
                guests = guests
            )
            apiService.searchAvailableTables(request).data?.map { it.toModel() } ?: emptyList()
        }
    }

    override suspend fun makeReservation(
        tableId: String,
        timeSlotId: String,
        locationId: String,
        date: String,
        guests: Int
    ): Result<ConfirmedReservationModel> {
        return safeResult {
            val request = MakeReservationRequest(
                tableId = tableId,
                timeSlotId = timeSlotId,
                locationId = locationId,
                date = date,
                guests = guests
            )
            val response = apiService.makeReservation(request)
            response.data?.toModel() ?: throw Exception("Data is null")
        }
    }

    override suspend fun cancelReservation(reservationId: String): Result<Unit> {
        return safeResult {
            apiService.cancelReservation(reservationId)
        }
    }

    override suspend fun editReservation(
        reservationId: String,
        timeSlotId: String,
        date: String,
        guests: Int
    ): Result<ConfirmedReservationModel> {
        return safeResult {
            val request = EditReservationRequest(
                timeSlotId = timeSlotId,
                date = date,
                guests = guests
            )
            val response = apiService.editReservation(reservationId, request)
            response.data?.toModel() ?: throw Exception(AppErrors.UNKNOWN_ERROR)
        }
    }
}
