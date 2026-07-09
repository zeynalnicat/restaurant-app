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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class UpdateReservationFeedbackUseCaseTest {

    private val repository: FeedbackRepository = mockk()
    private lateinit var useCase: UpdateReservationFeedbackUseCase

    @Before
    fun setUp() {
        useCase = UpdateReservationFeedbackUseCase(repository)
    }

    private val reservationId = "res-001"
    private val feedbackRequest = FeedbackRequestEntity(
        feedbacks = listOf(
            FeedbackRequestDetailEntity(
                type = FeedbackType.SERVICE_QUALITY,
                description = "Updated feedback",
                rating = 5.0,
            )
        )
    )
    private val params = UpdateReservationFeedbackUseCase.Params(
        reservationId = reservationId,
        feedbacks = feedbackRequest
    )

    @Test
    fun `invoke returns success when repository succeeds`() = runTest {
        // Arrange
        coEvery { repository.updateFeedback(reservationId, feedbackRequest) } returns Result.success(Unit)

        // Act
        val result = useCase(params)

        // Assert
        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { repository.updateFeedback(reservationId, feedbackRequest) }
    }

    @Test
    fun `invoke forwards correct params to repository`() = runTest {
        // Arrange
        coEvery { repository.updateFeedback(reservationId, feedbackRequest) } returns Result.success(Unit)

        // Act
        useCase(params)

        // Assert
        coVerify { repository.updateFeedback(reservationId, feedbackRequest) }
    }

    @Test
    fun `invoke propagates failure when repository returns failure`() = runTest {
        // Arrange
        val exception = AppException.HttpException(code = 404, errorBody = "Reservation not found")
        coEvery { repository.updateFeedback(reservationId, feedbackRequest) } returns Result.failure(exception)

        // Act
        val result = useCase(params)

        // Assert
        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }
}
