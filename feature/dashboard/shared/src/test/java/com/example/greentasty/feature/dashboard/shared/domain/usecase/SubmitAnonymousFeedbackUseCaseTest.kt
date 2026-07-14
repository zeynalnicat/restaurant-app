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
        reservationId = reservationId,
        serviceRating = 4.5,
        serviceComment = "Great service",
        cuisineRating = 3.5,
        cuisineComment = "Good food"
    )
    private val params = SubmitAnonymousFeedbackUseCase.Params(
        reservationId = reservationId,
        token = token,
        feedbacks = feedbackRequest
    )

    @Test
    fun `invoke returns success when repository succeeds`() = runTest {
        coEvery { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) } returns
            Result.success(Unit)

        val result = useCase(params)

        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) }
    }

    @Test
    fun `invoke forwards correct params including token to repository`() = runTest {
        coEvery { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) } returns
            Result.success(Unit)

        useCase(params)

        coVerify { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) }
    }

    @Test
    fun `invoke propagates failure when repository returns failure`() = runTest {
        val exception = AppException.HttpException(code = 401, errorBody = "Unauthorized")
        coEvery { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) } returns
            Result.failure(exception)

        val result = useCase(params)

        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }

    @Test
    fun `invoke propagates HttpException with suggestions on profanity failure`() = runTest {
        val suggestions = listOf("The waiter was not very attentive.")
        val exception = AppException.HttpException(
            code = 400,
            errorBody = "contains profanity",
            suggestions = suggestions
        )
        coEvery { repository.submitAnonymousFeedback(reservationId, token, feedbackRequest) } returns
            Result.failure(exception)

        val result = useCase(params)

        assertTrue(result.isFailure)
        val ex = result.exceptionOrNull() as AppException.HttpException
        assertEquals(suggestions, ex.suggestions)
    }
}
