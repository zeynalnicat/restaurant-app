package com.example.greentasty.feature.dashboard.reservations.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.database.data.network.ReservationDao
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toEntity
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toModel
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.mapper.toWaiterModel
import com.example.greentasty.feature.dashboard.reservations.data.model.CreateOrderRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.CreateReservationRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.EditReservationRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.network.remote.ReservationsApi
import com.example.greentasty.feature.dashboard.reservations.domain.model.AnonymousFeedbackQrModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationOrderModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import org.koin.core.annotation.Single

@Single
class ReservationsRepositoryImpl(
    private val reservationsApi: ReservationsApi,
    private val reservationDao: ReservationDao,
) : BaseRepository(), ReservationsRepository {


    override suspend fun getUserReservations(): Result<List<UserReservationModel>> {
        return safeResult {
            when (val response = reservationsApi.fetchUserReservations()) {
                is NetworkResult.Failure -> {
                    emptyList()
                }

                is NetworkResult.Success -> {
                    response.data.map { it.toModel() }
                }
            }

        }
    }

    override suspend fun getWaiterReservations(
        date: String,
        timeSlotId: String?,
        tableId: String?,
        page: Int,
        size: Int
    ): Result<List<WaiterReservationModel>> {
        return safeResult {
            when (val response = reservationsApi.fetchWaiterReservations(
                date = date,
                timeSlotId = timeSlotId,
                tableId = tableId,
                page = page,
                size = size
            )) {
                is NetworkResult.Failure -> {
                    emptyList()
                }

                is NetworkResult.Success -> {
                    response.data.map { it.toModel() }
                }
            }

        }
    }

    override suspend fun getAvailableTimes(): Result<List<TimeSlotModel>> {
        return safeResult {
            when (val response = reservationsApi.getAvailableTimes()) {
                is NetworkResult.Failure -> {
                    emptyList()
                }

                is NetworkResult.Success -> {
                    response.data.map { it.toModel() }
                }
            }
        }
    }

    override suspend fun getTables(locationId: String): Result<List<TableModel>> {
        return safeResult {
            when (val response = reservationsApi.fetchTables(locationId)) {
                is NetworkResult.Failure -> {
                    emptyList()
                }

                is NetworkResult.Success -> {
                    response.data.map { it.toModel() }
                }
            }

        }
    }

    override suspend fun searchCustomers(query: String): Result<List<CustomerModel>> {
        return safeResult {
            when (val response = reservationsApi.searchCustomers(query)) {
                is NetworkResult.Failure -> {
                    emptyList()
                }

                is NetworkResult.Success -> {
                    response.data.map { it.toModel() }
                }
            }

        }
    }

    override suspend fun createReservation(
        guestType: CustomerType,
        customerId: String?,
        tableId: String,
        timeSlotId: String,
        date: String,
        guests: Int,
    ): Result<WaiterReservationModel> {
        return safeResult {
            when (val response = reservationsApi.createReservation(
                CreateReservationRequestDto(
                    guestType = guestType.title,
                    customerId = customerId,
                    tableId = tableId,
                    timeSlotId = timeSlotId,
                    date = date,
                    guests = guests,
                )
            )) {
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

    override suspend fun generateAnonymousFeedbackQr(reservationId: String): Result<AnonymousFeedbackQrModel> {
        return safeResult {
            when (val response = reservationsApi.generateAnonymousFeedbackQr(reservationId)) {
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

    override suspend fun cancelReservation(reservationId: String): Result<Unit> {
        return safeResult {
            when (val response = reservationsApi.cancelReservation(reservationId)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message
                    )
                }

                is NetworkResult.Success -> Unit
            }
        }
    }

    override suspend fun editReservation(
        reservationId: String,
        date: String,
        timeSlotId: String,
        guestCount: Int
    ): Result<UserReservationModel> {
        return safeResult {
            when (val response = reservationsApi.editReservation(
                reservationId,
                EditReservationRequestDto(
                    date = date,
                    timeSlotId = timeSlotId,
                    guests = guestCount
                )
            )) {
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

    override suspend fun createOrder(
        reservationId: String,
        items: List<OrderDishModel>
    ): Result<Unit> {
        return safeResult {
            when (val response = reservationsApi.createOrder(
                reservationId,
                CreateOrderRequestDto(
                    items.map { it.toRequestDto() }
                )
            )) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message
                    )
                }

                is NetworkResult.Success -> Unit
            }
        }
    }

    override suspend fun searchDish(
        locationId: String,
        query: String
    ): Result<List<OrderDishModel>> {
        return safeResult {
            when (val response = reservationsApi.searchDish(locationId, query)) {
                is NetworkResult.Failure -> {
                    emptyList()
                }

                is NetworkResult.Success -> {
                    response.data.map {
                        it.toModel()
                    }
                }
            }
        }

    }

    override suspend fun getReservationOrder(reservationId: String): Result<ReservationOrderModel> {
        return safeResult {
            when (val response = reservationsApi.getReservationOrder(reservationId)) {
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

    override suspend fun updateOrder(
        reservationId: String,
        items: List<OrderDishModel>
    ): Result<Unit> {
        return safeResult {
            when (val response = reservationsApi.updateOrder(
                reservationId,
                CreateOrderRequestDto(
                    items.map { it.toRequestDto() }
                )
            )) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message
                    )
                }

                is NetworkResult.Success -> Unit
            }
        }
    }

    override suspend fun saveReservationsLocally(reservations: List<UserReservationModel>): Result<Unit> {
        return safeResult {
            reservationDao.insertReservation(reservations.map { it.toEntity() })
        }

    }

    override suspend fun saveWaiterReservationsLocally(reservations: List<WaiterReservationModel>): Result<Unit> {
        return safeResult {
            reservationDao.insertReservation(reservations.map { it.toEntity() })
        }
    }

    override suspend fun getWaiterReservationsFromLocal(): Result<List<WaiterReservationModel>> {
        return safeResult {
            reservationDao.getAllReservations().map { it.toWaiterModel() }
        }
    }

    override suspend fun getReservationsFromLocal(): Result<List<UserReservationModel>> {
        return safeResult {
            reservationDao.getAllReservations().map { it.toModel() }
        }
    }

    override suspend fun removeReservationsFromLocal(): Result<Unit> {
        return safeResult {
            reservationDao.deleteAllReservations()
        }
    }

}
