package com.example.greentasty.feature.dashboard.reservations.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.database.SecureTokenStorage
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toModel
import com.example.greentasty.feature.dashboard.reservations.data.network.ReservationsApi
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationsModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Single


@Single
class ReservationsRepositoryImpl(
    private val reservationsApi: ReservationsApi,
    private val secureTokenStorage: SecureTokenStorage
) : BaseRepository(), ReservationsRepository {


    override suspend fun getReservations(): Result<List<UserReservationsModel>> {
        return safeResult {
            val idToken = secureTokenStorage.getIdToken()
            val response = reservationsApi.fetchUserReservations(idToken ?: "")

            val reservations = response.data ?: throw AppException.HttpException(code = 500, response.message)

            reservations.map { it.toModel() }
        }
    }

    override suspend fun getAvailableTimes(): Result<List<TimeSlotModel>> {
        return safeResult {
            val idToken = secureTokenStorage.getIdToken()
            val response = reservationsApi.getAvailableTimes(idToken ?: "")

            val timeSlots = response.data ?: throw AppException.HttpException(code = 500, response.message)

            timeSlots.map { it.toModel() }
        }
    }

    override suspend fun getTables(locationId: String): Result<List<TableModel>> {
        return safeResult {
            val idToken = secureTokenStorage.getIdToken()
            val response = reservationsApi.fetchTables(locationId, idToken ?: "")

            val tables = response.data ?: throw AppException.HttpException(code = 500, response.message)

            tables.map { it.toModel() }
        }
    }


}
