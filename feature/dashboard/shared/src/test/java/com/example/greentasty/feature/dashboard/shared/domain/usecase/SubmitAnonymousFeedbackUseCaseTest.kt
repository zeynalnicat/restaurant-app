package com.example.greentasty.feature.dashboard.shared.domain.usecase

import com.example.greentasty.core.common.AppException
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestDetailEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.domain.repository.FeedbackRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class SubmitAnonymousFeedbackUseCaseTest {

    private val repository: FeedbackRepository = mockk()
    private lateinit var useCase: SubmitAnonymousFeedbackUseCase

    @Before
    fun setUp() {
        useCase = SubmitAnonymousFeedbackUseCase(repository)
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
    private val params = SubmitAnonymousFeedbackUseCase.Params(
        reservationId = reservationId,
        token = token,
        feedbacks = feedbackRequest
    )

    @Test
    fun `invoke returns success with message when repository succeeds`() = runTest {
        // Arrange
        coEvery { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) } returns
            Result.success("Thank you for your feedback")

        // Act
        val result = useCase(params)

        // Assert
        assertTrue(result.isSuccess)
        assertEquals("Thank you for your feedback", result.getOrThrow())
        coVerify(exactly = 1) { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) }
    }

    @Test
    fun `invoke forwards correct params including token to repository`() = runTest {
        // Arrange
        coEvery { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) } returns
            Result.success(null)

        // Act
        useCase(params)

        // Assert
        coVerify { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) }
    }

    @Test
    fun `invoke returns success with null message when repository returns null`() = runTest {
        // Arrange
        coEvery { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) } returns
            Result.success(null)

        // Act
        val result = useCase(params)

        // Assert
        assertTrue(result.isSuccess)
        assertNull(result.getOrThrow())
    }

    @Test
    fun `invoke propagates failure when repository returns failure`() = runTest {
        // Arrange
        val exception = AppException.HttpException(code = 401, errorBody = "Unauthorized")
        coEvery { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) } returns
            Result.failure(exception)

        // Act
        val result = useCase(params)

        // Assert
        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }
}
