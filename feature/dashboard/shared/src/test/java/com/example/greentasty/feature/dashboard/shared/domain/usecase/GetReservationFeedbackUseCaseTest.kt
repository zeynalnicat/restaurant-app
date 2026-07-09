package com.example.greentasty.feature.dashboard.shared.domain.usecase

import com.example.greentasty.core.common.AppException
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.repository.FeedbackRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetReservationFeedbackUseCaseTest {

    private val repository: FeedbackRepository = mockk()
    private lateinit var useCase: GetReservationFeedbackUseCase

    @Before
    fun setUp() {
        useCase = GetReservationFeedbackUseCase(repository)
    }

    private val reservationId = "res-001"

    @Test
    fun `invoke returns list of feedback models on success`() = runTest {
        // Arrange
        val models = listOf(
            FeedbackDetailModel(
                feedbackId = "f-1",
                type = FeedbackType.SERVICE_QUALITY,
                comment = "Great",
                rating = 5.0,
                createdAt = "2024-01-01",
                waiterDetails = WaiterDetailsModel.EMPTY,
            )
        )
        coEvery { repository.getFeedback(reservationId) } returns Result.success(models)

        // Act
        val result = useCase(GetReservationFeedbackUseCase.Params(reservationId))

        // Assert
        assertTrue(result.isSuccess)
        assertEquals(models, result.getOrThrow())
    }

    @Test
    fun `invoke returns failure when repository fails`() = runTest {
        // Arrange
        val exception = AppException.HttpException(code = 500, errorBody = "Error")
        coEvery { repository.getFeedback(reservationId) } returns Result.failure(exception)

        // Act
        val result = useCase(GetReservationFeedbackUseCase.Params(reservationId))

        // Assert
        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }
}
