package com.example.greentasty.feature.dashboard.shared.domain.usecase

import com.example.greentasty.core.common.AppException
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackDetailModel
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

    private val feedbackModel = FeedbackDetailModel(
        feedbackId = "f-1",
        serviceRating = 4.5,
        serviceComment = "Great service",
        cuisineRating = 3.5,
        cuisineComment = "Good food",
        createdAt = "2024-01-01",
        waiterDetails = WaiterDetailsModel.EMPTY
    )

    @Test
    fun `invoke returns feedback model on success`() = runTest {
        coEvery { repository.getFeedback(reservationId) } returns Result.success(feedbackModel)

        val result = useCase(GetReservationFeedbackUseCase.Params(reservationId))

        assertTrue(result.isSuccess)
        assertEquals(feedbackModel, result.getOrThrow())
    }

    @Test
    fun `invoke maps service and cuisine fields correctly`() = runTest {
        coEvery { repository.getFeedback(reservationId) } returns Result.success(feedbackModel)

        val result = useCase(GetReservationFeedbackUseCase.Params(reservationId))

        val model = result.getOrThrow()
        assertEquals(4.5, model.serviceRating, 0.0)
        assertEquals("Great service", model.serviceComment)
        assertEquals(3.5, model.cuisineRating, 0.0)
        assertEquals("Good food", model.cuisineComment)
    }

    @Test
    fun `invoke returns failure when repository fails`() = runTest {
        val exception = AppException.HttpException(code = 500, errorBody = "Error")
        coEvery { repository.getFeedback(reservationId) } returns Result.failure(exception)

        val result = useCase(GetReservationFeedbackUseCase.Params(reservationId))

        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }

    @Test
    fun `invoke returns failure with 404 when feedback not found`() = runTest {
        val exception = AppException.HttpException(code = 404, errorBody = "Not found")
        coEvery { repository.getFeedback(reservationId) } returns Result.failure(exception)

        val result = useCase(GetReservationFeedbackUseCase.Params(reservationId))

        assertTrue(result.isFailure)
        val ex = result.exceptionOrNull() as AppException.HttpException
        assertEquals(404, ex.code)
    }
}
