package com.example.greentasty.feature.dashboard.reservations.domain.repository

import com.example.greentasty.feature.dashboard.reservations.domain.model.AnonymousFeedbackQrModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationOrderModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType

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

    suspend fun searchCustomers(query: String): Result<List<CustomerModel>>

    suspend fun createReservation(
        guestType: CustomerType,
        customerId: String? = null,
        tableId: String,
        timeSlotId: String,
        date: String,
        guests: Int,
    ): Result<WaiterReservationModel>

    suspend fun generateAnonymousFeedbackQr(reservationId: String): Result<AnonymousFeedbackQrModel>

    suspend fun cancelReservation(reservationId: String): Result<Unit>

    suspend fun editReservation(
        reservationId: String,
        date: String,
        timeSlotId: String,
        guestCount: Int,
    ): Result<UserReservationModel>

    suspend fun createOrder(
        reservationId: String,
        items: List<OrderDishModel>,
    ): Result<Unit>

    suspend fun searchDish(
        locationId: String,
        query: String
    ): Result<List<OrderDishModel>>

    suspend fun getReservationOrder(
        reservationId: String
    ): Result<ReservationOrderModel>

    suspend fun updateOrder(
        reservationId: String,
        items: List<OrderDishModel>,
    ): Result<Unit>

    suspend fun saveReservationsLocally(reservations: List<UserReservationModel>): Result<Unit>

    suspend fun saveWaiterReservationsLocally(reservations: List<WaiterReservationModel>): Result<Unit>

    suspend fun getWaiterReservationsFromLocal(): Result<List<WaiterReservationModel>>


    suspend fun getReservationsFromLocal(): Result<List<UserReservationModel>>

    suspend fun removeReservationsFromLocal(): Result<Unit>
}
