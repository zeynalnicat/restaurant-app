package com.example.greentasty.feature.dashboard.book_table.data.repository

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.feature.dashboard.book_table.data.remote.BookTableApi
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.LocationDto
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.TableDto
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class BookTableRepositoryImplTest {

    private val apiService: BookTableApi = mockk()
    private lateinit var repository: BookTableRepositoryImpl

    @Before
    fun setUp() {
        repository = BookTableRepositoryImpl(apiService)
    }

    @Test
    fun `fetchRestaurantLocations success should return list of models`() = runTest {
        val dtos = listOf(LocationDto("1", "Location 1"))
        val response = NetworkResponseModel(data = dtos, message = "Success")
        coEvery { apiService.fetchRestaurantLocations() } returns response

        val result = repository.fetchRestaurantLocations()

        assertTrue(result.isSuccess)
        assertEquals(1, result.getOrNull()?.size)
        assertEquals("1", result.getOrNull()?.first()?.id)
        assertEquals("Location 1", result.getOrNull()?.first()?.name)
    }

    @Test
    fun `searchAvailableTables success should return list of models`() = runTest {
        val dtos = listOf(
            TableDto(
                tableId = "t1",
                locationAddress = "Addr",
                tableNumber = 1,
                capacity = 4,
                imageUrl = "",
                date = "2023-10-10",
                availableSlots = emptyList()
            )
        )
        val response = NetworkResponseModel(data = dtos, message = "Success")
        coEvery { apiService.searchAvailableTables(any()) } returns response

        val result = repository.searchAvailableTables("loc1", "2023-10-10", "10:00 AM", 2)

        assertTrue(result.isSuccess)
        assertEquals(1, result.getOrNull()?.size)
        assertEquals("t1", result.getOrNull()?.first()?.tableId)
    }

    @Test
    fun `api error should return failure result`() = runTest {
        coEvery { apiService.fetchRestaurantLocations() } throws Exception("API Error")

        val result = repository.fetchRestaurantLocations()

        assertTrue(result.isFailure)
    }
}
