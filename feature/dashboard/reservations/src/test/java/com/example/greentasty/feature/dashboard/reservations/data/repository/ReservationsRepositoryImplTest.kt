package com.example.greentasty.feature.dashboard.reservations.data.repository

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.database.data.network.ReservationDao
import com.example.greentasty.feature.dashboard.reservations.data.model.Status
import com.example.greentasty.feature.dashboard.reservations.data.model.UserReservationsResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.network.remote.ReservationsApi
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ReservationsRepositoryImplTest {

    private val api: ReservationsApi = mockk()

    private val dao: ReservationDao = mockk()

    private lateinit var repository: ReservationsRepositoryImpl

    @Before
    fun setUp() {
        repository = ReservationsRepositoryImpl(api,dao)
    }

    @Test
    fun `getUserReservations success should return list of models`() = runTest {
        val response = NetworkResult.Success(
            data = listOf(
                UserReservationsResponseModel(
                    reservationId = "1",
                    locationName = "Location Name",
                    date = "2023-10-10",
                    timeFrom = "10:00",
                    timeTo = "11:00",
                    guests = 2,
                    status = Status.RESERVED
                )
            ),
        )
        coEvery { api.fetchUserReservations() } returns response

        val result = repository.getUserReservations()

        assertTrue(result.isSuccess)
        assertEquals(1, result.getOrNull()?.size)
        assertEquals("1", result.getOrNull()?.first()?.reservationId)
    }

    @Test
    fun `getUserReservations failure should return failure result`() = runTest {
        coEvery { api.fetchUserReservations() } throws Exception("Network error")

        val result = repository.getUserReservations()

        assertTrue(result.isFailure)
    }
}
