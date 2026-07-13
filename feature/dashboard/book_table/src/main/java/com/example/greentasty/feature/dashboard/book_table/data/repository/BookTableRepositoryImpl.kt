package com.example.greentasty.feature.dashboard.book_table.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.model.NetworkResult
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
            when (val response = apiService.fetchRestaurantLocations()) {
                is NetworkResult.Failure -> {
                    emptyList()
                }

                is NetworkResult.Success -> {
                    response.data.map { it.toModel() }
                }
            }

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
            when (val response = apiService.searchAvailableTables(request)) {
                is NetworkResult.Failure -> {
                    emptyList()
                }

                is NetworkResult.Success -> {
                    response.data.map { it.toModel() }
                }
            }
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
            when (val response = apiService.makeReservation(request)) {
                is NetworkResult.Failure -> {
                    throw AppException.UnknownException(customUiText = AppErrors.UNKNOWN_ERROR)
                }

                is NetworkResult.Success -> {
                    response.data.toModel()
                }
            }
        }
    }

    override suspend fun cancelReservation(reservationId: String): Result<Unit> {
        return safeResult {
            when (val response = apiService.cancelReservation(reservationId)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message
                    )
                }

                is NetworkResult.Success -> {
                    Unit
                }
            }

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
            when (val response = apiService.editReservation(reservationId, request)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message
                    )
                }

                is NetworkResult.Success -> {
                    response.data.toModel()
                }
            }
        }
    }
}
