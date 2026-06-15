package com.example.greentasty.feature.dashboard.reservations.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.database.SecureTokenStorage
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toModel
import com.example.greentasty.feature.dashboard.reservations.data.network.ReservationsApi
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Single


@Single
class ReservationsRepositoryImpl(
    private val reservationsApi: ReservationsApi,
    private val secureTokenStorage: SecureTokenStorage
) : BaseRepository(), ReservationsRepository {


    override suspend fun getReservations(): Result<List<ReservationsModel>> {
        return safeResult {
            val idToken = secureTokenStorage.getIdToken()
            val response = reservationsApi.fetchReservations(idToken ?: "")

            val reservations = response.data ?: throw AppException.HttpException(code = 500, response.message)

            reservations.map { it.toModel() }
        }
    }


}