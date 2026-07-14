package com.example.greentasty.feature.dashboard.shared.domain.usecase

import com.example.greentasty.core.common.AppException
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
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

    private val feedbackRequest = FeedbackRequestEntity(
        reservationId = "res-001",
        serviceRating = 5.0,
        serviceComment = "Updated feedback",
        cuisineRating = 4.0,
        cuisineComment = "Better food"
    )
    private val params = UpdateReservationFeedbackUseCase.Params(feedbacks = feedbackRequest)

    @Test
    fun `invoke returns success when repository succeeds`() = runTest {
        coEvery { repository.updateFeedback(feedbackRequest) } returns Result.success(Unit)

        val result = useCase(params)

        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { repository.updateFeedback(feedbackRequest) }
    }

    @Test
    fun `invoke forwards correct feedbacks to repository`() = runTest {
        coEvery { repository.updateFeedback(feedbackRequest) } returns Result.success(Unit)

        useCase(params)

        coVerify { repository.updateFeedback(feedbackRequest) }
    }

    @Test
    fun `invoke propagates failure when repository returns failure`() = runTest {
        val exception = AppException.HttpException(code = 404, errorBody = "Reservation not found")
        coEvery { repository.updateFeedback(feedbackRequest) } returns Result.failure(exception)

        val result = useCase(params)

        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }

    @Test
    fun `invoke propagates HttpException with suggestions on profanity failure`() = runTest {
        val suggestions = listOf("The service was not satisfactory.")
        val exception = AppException.HttpException(
            code = 400,
            errorBody = "contains profanity",
            suggestions = suggestions
        )
        coEvery { repository.updateFeedback(feedbackRequest) } returns Result.failure(exception)

        val result = useCase(params)

        assertTrue(result.isFailure)
        val ex = result.exceptionOrNull() as AppException.HttpException
        assertEquals(suggestions, ex.suggestions)
    }
}
