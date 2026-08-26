package com.example.greentasty.feature.dashboard.shared.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.WaiterDetailsResponseDto
import com.example.greentasty.feature.dashboard.shared.data.network.FeedbackApi
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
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
        reservationId = reservationId,
        serviceRating = 4.5,
        serviceComment = "Great service",
        cuisineRating = 3.5,
        cuisineComment = "Good food"
    )

    // ── getFeedbackDetails ────────────────────────────────────────────────────

    @Test
    fun `getFeedbackDetails returns mapped WaiterDetailsModel on success`() = runTest {
        val dto = WaiterDetailsResponseDto(
            waiterId = "w-1",
            firstName = "John",
            lastName = "Doe",
            imageUrl = "https://img.example.com/waiter.jpg",
            rating = 4.8,
        )
        coEvery { feedbackApi.fetchFeedbackDetails(reservationId) } returns NetworkResult.Success(dto)

        val result = repository.getFeedbackDetails(reservationId)

        assertTrue(result.isSuccess)
        val model = result.getOrThrow()
        assertEquals("w-1", model.waiterId)
        assertEquals("John", model.firstName)
        assertEquals(4.8, model.rating, 0.0)
    }

    @Test
    fun `getFeedbackDetails returns HttpException failure on 404`() = runTest {
        coEvery { feedbackApi.fetchFeedbackDetails(reservationId) } returns
            NetworkResult.Failure("Not found", 404)

        val result = repository.getFeedbackDetails(reservationId)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(404, exception.code)
        assertTrue(exception.isNotFound)
    }

    @Test
    fun `getFeedbackDetails returns NoInternetException on IOException`() = runTest {
        coEvery { feedbackApi.fetchFeedbackDetails(reservationId) } throws
            IOException("Network unreachable")

        val result = repository.getFeedbackDetails(reservationId)

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }

    // ── submitFeedback ────────────────────────────────────────────────────────

    @Test
    fun `submitFeedback returns success Unit on 200`() = runTest {
        coEvery { feedbackApi.submitFeedback(any()) } returns NetworkResult.Success(Unit)

        val result = repository.submitFeedback(feedbackRequest)

        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { feedbackApi.submitFeedback(any()) }
    }

    @Test
    fun `submitFeedback returns HttpException with suggestions on profanity 400`() = runTest {
        val suggestions = listOf("The waiter was not very attentive.")
        coEvery { feedbackApi.submitFeedback(any()) } returns
            NetworkResult.Failure("contains profanity", 400, suggestions = suggestions)

        val result = repository.submitFeedback(feedbackRequest)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(400, exception.code)
        assertEquals("contains profanity", exception.errorBody)
        assertEquals(suggestions, exception.suggestions)
    }

    @Test
    fun `submitFeedback returns HttpException without suggestions on regular 400`() = runTest {
        coEvery { feedbackApi.submitFeedback(any()) } returns
            NetworkResult.Failure("Invalid feedback data", 400)

        val result = repository.submitFeedback(feedbackRequest)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(400, exception.code)
        assertNull(exception.suggestions)
    }

    @Test
    fun `submitFeedback returns HttpException on 500`() = runTest {
        coEvery { feedbackApi.submitFeedback(any()) } returns
            NetworkResult.Failure("Internal Server Error", 500)

        val result = repository.submitFeedback(feedbackRequest)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(500, exception.code)
        assertTrue(exception.isServerError)
    }

    @Test
    fun `submitFeedback returns NoInternetException on IOException`() = runTest {
        coEvery { feedbackApi.submitFeedback(any()) } throws IOException("Network unreachable")

        val result = repository.submitFeedback(feedbackRequest)

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }

    // ── getFeedback ───────────────────────────────────────────────────────────

    @Test
    fun `getFeedback returns mapped FeedbackDetailModel on success`() = runTest {
        val dto = FeedbackDetailResponseDto(
            feedbackId = "f-1",
            serviceRating = 4.5,
            serviceComment = "Good service",
            cuisineRating = 3.0,
            cuisineComment = "OK food",
            createdAt = "2024-01-01",
            waiterDetails = null
        )
        coEvery { feedbackApi.getFeedback(reservationId) } returns NetworkResult.Success(dto)

        val result = repository.getFeedback(reservationId)

        assertTrue(result.isSuccess)
        val model = result.getOrThrow()
        assertEquals("f-1", model.feedbackId)
        assertEquals(4.5, model.serviceRating, 0.0)
        assertEquals("Good service", model.serviceComment)
        assertEquals(3.0, model.cuisineRating, 0.0)
        assertEquals("OK food", model.cuisineComment)
    }

    @Test
    fun `getFeedback returns HttpException on 404`() = runTest {
        coEvery { feedbackApi.getFeedback(reservationId) } returns
            NetworkResult.Failure("Not found", 404)

        val result = repository.getFeedback(reservationId)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(404, exception.code)
    }

    @Test
    fun `getFeedback returns NoInternetException on IOException`() = runTest {
        coEvery { feedbackApi.getFeedback(reservationId) } throws IOException("Network unreachable")

        val result = repository.getFeedback(reservationId)

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }

    // ── updateFeedback ────────────────────────────────────────────────────────

    @Test
    fun `updateFeedback returns success Unit on 200`() = runTest {
        coEvery { feedbackApi.updateFeedback(any()) } returns NetworkResult.Success(Unit)

        val result = repository.updateFeedback(feedbackRequest)

        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { feedbackApi.updateFeedback(any()) }
    }

    @Test
    fun `updateFeedback returns HttpException with suggestions on profanity 400`() = runTest {
        val suggestions = listOf("The service was not satisfactory.")
        coEvery { feedbackApi.updateFeedback(any()) } returns
            NetworkResult.Failure("contains profanity", 400, suggestions = suggestions)

        val result = repository.updateFeedback(feedbackRequest)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(400, exception.code)
        assertEquals(suggestions, exception.suggestions)
    }

    @Test
    fun `updateFeedback returns HttpException on 404`() = runTest {
        coEvery { feedbackApi.updateFeedback(any()) } returns
            NetworkResult.Failure("Reservation not found", 404)

        val result = repository.updateFeedback(feedbackRequest)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(404, exception.code)
        assertEquals("Reservation not found", exception.errorBody)
        assertTrue(exception.isNotFound)
    }

    @Test
    fun `updateFeedback returns NoInternetException on IOException`() = runTest {
        coEvery { feedbackApi.updateFeedback(any()) } throws IOException("Network unreachable")

        val result = repository.updateFeedback(feedbackRequest)

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }

    // ── submitAnonymousFeedback ───────────────────────────────────────────────

    @Test
    fun `submitAnonymousFeedback returns success Unit on 200`() = runTest {
        coEvery { feedbackApi.submitAnonymousFeedback(reservationId, token, any()) } returns
            NetworkResult.Success(Unit)

        val result = repository.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { feedbackApi.submitAnonymousFeedback(reservationId, token, any()) }
    }

    @Test
    fun `submitAnonymousFeedback returns HttpException with suggestions on profanity 400`() = runTest {
        val suggestions = listOf("The waiter was not very attentive.")
        coEvery { feedbackApi.submitAnonymousFeedback(reservationId, token, any()) } returns
            NetworkResult.Failure("contains profanity", 400, suggestions = suggestions)

        val result = repository.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(400, exception.code)
        assertEquals(suggestions, exception.suggestions)
    }

    @Test
    fun `submitAnonymousFeedback returns HttpException on 401 unauthorized`() = runTest {
        coEvery { feedbackApi.submitAnonymousFeedback(reservationId, token, any()) } returns
            NetworkResult.Failure("Unauthorized", 401)

        val result = repository.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        assertTrue(result.isFailure)
        val exception = result.exceptionOrNull() as AppException.HttpException
        assertEquals(401, exception.code)
        assertTrue(exception.isUnauthorized)
    }

    @Test
    fun `submitAnonymousFeedback returns NoInternetException on IOException`() = runTest {
        coEvery { feedbackApi.submitAnonymousFeedback(reservationId, token, any()) } throws
            IOException("Network unreachable")

        val result = repository.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.NoInternetException)
    }
}
