package com.example.greentasty.feature.dashboard.shared.data.repository

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackTypeDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitAnonymousFeedbackResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.WaiterDetailsResponseDto
import com.example.greentasty.feature.dashboard.shared.data.network.FeedbackApi
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestDetailEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.IOException

class FeedbackRepositoryImplTest {

    private val feedbackApi: FeedbackApi = mockk()
    private lateinit var repository: FeedbackRepositoryImpl

    @Before
    fun setUp() {
        repository = FeedbackRepositoryImpl(feedbackApi)
    }

    private val reservationId = "res-001"
    private val token = "anon-token-xyz"

    private val feedbackRequest = FeedbackRequestEntity(
        feedbacks = listOf(
            FeedbackRequestDetailEntity(
                type = FeedbackType.SERVICE_QUALITY,
                description = "Great service",
                rating = 4.5,
            )
        )
    )

    // ── getFeedbackDetails ────────────────────────────────────────────────────

    @Test
    fun `getFeedbackDetails returns mapped WaiterDetailsModel on success`() = runTest {
        // Arrange
        val dto = WaiterDetailsResponseDto(
            waiterId = "w-1",
            firstName = "John",
            lastName = "Doe",
            imageUrl = "https://img.example.com/waiter.jpg",
            rating = 4.8,
        )
        coEvery { feedbackApi.fetchFeedbackDetails(reservationId) } returns dto

        // Act
        val result = repository.getFeedbackDetails(reservationId)

        // Assert
        assertTrue(result.isSuccess)
        val model = result.getOrThrow()
        assertEquals("w-1", model.waiterId)
        assertEquals("John", model.firstName)
        assertEquals(4.8, model.rating, 0.0)
    }

    @Test
    fun `getFeedbackDetails returns HttpException failure when response data is null`() = runTest {
        // Arrange
        coEvery { feedbackApi.fetchFeedbackDetails(reservationId) } returns null

        // Act
        val result = repository.getFeedbackDetails(reservationId)

        // Assert
        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(500, exception.code)
    }

    @Test
    fun `getFeedbackDetails returns NoInternetException failure on IOException`() = runTest {
        // Arrange
        coEvery { feedbackApi.fetchFeedbackDetails(reservationId) } throws IOException("Network unreachable")

        // Act
        val result = repository.getFeedbackDetails(reservationId)

        // Assert
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }

    // ── submitFeedback ────────────────────────────────────────────────────────

    @Test
    fun `submitFeedback returns success Unit on 200`() = runTest {
        // Arrange
        coEvery { feedbackApi.submitFeedback(reservationId, any()) } returns
            ApiResult(statusCode = 200, body = NetworkResponseModel(message = "Submitted"))

        // Act
        val result = repository.submitFeedback(reservationId, feedbackRequest)

        // Assert
        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { feedbackApi.submitFeedback(reservationId, any()) }
    }

    @Test
    fun `submitFeedback returns HttpException failure on 400 bad request`() = runTest {
        // Arrange
        coEvery { feedbackApi.submitFeedback(reservationId, any()) } returns
            ApiResult(statusCode = 400, body = NetworkResponseModel(message = "Invalid feedback data"))

        // Act
        val result = repository.submitFeedback(reservationId, feedbackRequest)

        // Assert
        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(400, exception.code)
        assertEquals("Invalid feedback data", exception.errorBody)
    }

    @Test
    fun `submitFeedback returns HttpException failure on 500 server error`() = runTest {
        // Arrange
        coEvery { feedbackApi.submitFeedback(reservationId, any()) } returns
            ApiResult(statusCode = 500, body = NetworkResponseModel(message = "Internal Server Error"))

        // Act
        val result = repository.submitFeedback(reservationId, feedbackRequest)

        // Assert
        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(500, exception.code)
        assertTrue(exception.isServerError)
    }

    @Test
    fun `submitFeedback returns NoInternetException failure on IOException`() = runTest {
        // Arrange
        coEvery { feedbackApi.submitFeedback(reservationId, any()) } throws IOException("Network unreachable")

        // Act
        val result = repository.submitFeedback(reservationId, feedbackRequest)

        // Assert
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }

    // ── getFeedback ───────────────────────────────────────────────────────────

    @Test
    fun `getFeedback returns mapped list of FeedbackDetailModel on success`() = runTest {
        // Arrange
        val dtos = listOf(
            FeedbackDetailResponseDto(
                feedbackId = "f-1",
                type = FeedbackTypeDto.SERVICE_QUALITY,
                comment = "Good",
                rating = 4.0,
                createdAt = "2024-01-01",
                waiterDetails = null,
            )
        )
        coEvery { feedbackApi.getFeedback(reservationId) } returns dtos

        // Act
        val result = repository.getFeedback(reservationId)

        // Assert
        assertTrue(result.isSuccess)
        val models = result.getOrThrow()
        assertEquals(1, models.size)
        assertEquals("f-1", models.first().feedbackId)
        assertEquals(FeedbackType.SERVICE_QUALITY, models.first().type)
        assertEquals(4.0, models.first().rating, 0.0)
    }

    @Test
    fun `getFeedback returns empty list when data is empty`() = runTest {
        // Arrange
        coEvery { feedbackApi.getFeedback(reservationId) } returns emptyList()

        // Act
        val result = repository.getFeedback(reservationId)

        // Assert
        assertTrue(result.isSuccess)
        assertEquals(0, result.getOrThrow().size)
    }

    @Test
    fun `getFeedback returns HttpException failure when response data is null`() = runTest {
        // Arrange
        coEvery { feedbackApi.getFeedback(reservationId) } returns null

        // Act
        val result = repository.getFeedback(reservationId)

        // Assert
        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(500, exception.code)
    }

    @Test
    fun `getFeedback returns NoInternetException failure on IOException`() = runTest {
        // Arrange
        coEvery { feedbackApi.getFeedback(reservationId) } throws IOException("Network unreachable")

        // Act
        val result = repository.getFeedback(reservationId)

        // Assert
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }

    // ── updateFeedback ────────────────────────────────────────────────────────

    @Test
    fun `updateFeedback returns success Unit on 200`() = runTest {
        // Arrange
        coEvery { feedbackApi.updateFeedback(reservationId, any()) } returns
            ApiResult(statusCode = 200, body = NetworkResponseModel(message = "Updated"))

        // Act
        val result = repository.updateFeedback(reservationId, feedbackRequest)

        // Assert
        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { feedbackApi.updateFeedback(reservationId, any()) }
    }

    @Test
    fun `updateFeedback returns HttpException failure on 404 not found`() = runTest {
        // Arrange
        coEvery { feedbackApi.updateFeedback(reservationId, any()) } returns
            ApiResult(statusCode = 404, body = NetworkResponseModel(message = "Reservation not found"))

        // Act
        val result = repository.updateFeedback(reservationId, feedbackRequest)

        // Assert
        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(404, exception.code)
        assertEquals("Reservation not found", exception.errorBody)
        assertTrue(exception.isNotFound)
    }

    @Test
    fun `updateFeedback returns NoInternetException failure on IOException`() = runTest {
        // Arrange
        coEvery { feedbackApi.updateFeedback(reservationId, any()) } throws IOException("Network unreachable")

        // Act
        val result = repository.updateFeedback(reservationId, feedbackRequest)

        // Assert
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }

    // ── submitAnonymousFeedback ───────────────────────────────────────────────

    @Test
    fun `submitAnonymousFeedback returns success with response message on 200`() = runTest {
        // Arrange
        coEvery { feedbackApi.submitAnonymousFeedback(reservationId, token, any()) } returns
            ApiResult(
                statusCode = 200,
                body = NetworkResponseModel(
                    message = "Thank you for your feedback",
                    data = SubmitAnonymousFeedbackResponseDto(redirectUrl = "https://example.com/thanks"),
                ),
            )

        // Act
        val result = repository.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        // Assert
        assertTrue(result.isSuccess)
        assertEquals("Thank you for your feedback", result.getOrThrow())
    }

    @Test
    fun `submitAnonymousFeedback returns HttpException failure on 401 unauthorized`() = runTest {
        // Arrange
        coEvery { feedbackApi.submitAnonymousFeedback(reservationId, token, any()) } returns
            ApiResult(statusCode = 401, body = NetworkResponseModel(message = "Unauthorized"))

        // Act
        val result = repository.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        // Assert
        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(401, exception.code)
        assertTrue(exception.isUnauthorized)
    }

    @Test
    fun `submitAnonymousFeedback returns NoInternetException failure on IOException`() = runTest {
        // Arrange
        coEvery { feedbackApi.submitAnonymousFeedback(reservationId, token, any()) } throws
            IOException("Network unreachable")

        // Act
        val result = repository.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        // Assert
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }
}
