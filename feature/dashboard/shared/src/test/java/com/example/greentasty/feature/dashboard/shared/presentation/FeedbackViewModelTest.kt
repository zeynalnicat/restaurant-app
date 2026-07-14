package com.example.greentasty.feature.dashboard.shared.presentation

import app.cash.turbine.test
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.manager.ErrorManager
import com.example.greentasty.core.common.manager.SuccessManager
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.usecase.GetReservationFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.GetReservationWaiterDetailsUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.SubmitAnonymousFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.SubmitFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.UpdateReservationFeedbackUseCase
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.unmockkObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FeedbackViewModelTest {

    private val submitFeedbackUseCase: SubmitFeedbackUseCase = mockk()
    private val getReservationFeedbackUseCase: GetReservationFeedbackUseCase = mockk()
    private val updateReservationFeedbackUseCase: UpdateReservationFeedbackUseCase = mockk()
    private val getFeedbackDetailsUseCase: GetReservationWaiterDetailsUseCase = mockk()
    private val submitAnonymousFeedbackUseCase: SubmitAnonymousFeedbackUseCase = mockk()

    private lateinit var viewModel: FeedbackViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        mockkObject(SuccessManager)
        mockkObject(ErrorManager)
        coEvery { SuccessManager.emitSuccess(any()) } just Runs
        coEvery { ErrorManager.emitError(any()) } just Runs
        viewModel = FeedbackViewModel(
            submitFeedbackUseCase = submitFeedbackUseCase,
            getReservationFeedbackUseCase = getReservationFeedbackUseCase,
            updateReservationFeedbackUseCase = updateReservationFeedbackUseCase,
            getFeedbackDetailsUseCase = getFeedbackDetailsUseCase,
            submitAnonymousFeedbackUseCase = submitAnonymousFeedbackUseCase,
        )
    }

    @After
    fun tearDown() {
        unmockkObject(SuccessManager)
        unmockkObject(ErrorManager)
        Dispatchers.resetMain()
    }

    private val waiterDetails = WaiterDetailsModel(
        waiterId = "w-1",
        firstName = "John",
        lastName = "Doe",
        imageUrl = "https://img.example.com/waiter.jpg",
        rating = 4.8
    )

    private val defaultFeedbackModel = FeedbackDetailModel(
        feedbackId = "f-1",
        serviceRating = 4.5,
        serviceComment = "Good service",
        cuisineRating = 3.0,
        cuisineComment = "Average food",
        createdAt = "2024-01-01",
        waiterDetails = waiterDetails
    )

    // ── FeedbackTypeChanged ───────────────────────────────────────────────────

    @Test
    fun `FeedbackTypeChanged intent updates selectedFeedbackTab`() = runTest {
        viewModel.onIntent(FeedbackContract.Intent.FeedbackTypeChanged(FeedbackType.CUISINE_EXPERIENCE))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(FeedbackType.CUISINE_EXPERIENCE, viewModel.currentState.selectedFeedbackTab)
    }

    // ── FeedbackCommentChanged ────────────────────────────────────────────────

    @Test
    fun `FeedbackCommentChanged intent updates serviceComment when aboutServiceQuality is true`() = runTest {
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Excellent service", true))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Excellent service", viewModel.currentState.serviceComment)
        assertEquals("", viewModel.currentState.cuisineComment)
    }

    @Test
    fun `FeedbackCommentChanged intent updates cuisineComment when aboutServiceQuality is false`() = runTest {
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Tasty food", false))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Tasty food", viewModel.currentState.cuisineComment)
        assertEquals("", viewModel.currentState.serviceComment)
    }

    // ── RateQuality ───────────────────────────────────────────────────────────

    @Test
    fun `RateQuality intent updates serviceRating and selectedFeedbackTab when aboutServiceQuality is true`() = runTest {
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(4.5, true))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(4.5, viewModel.currentState.serviceRating, 0.0)
        assertEquals(FeedbackType.SERVICE_QUALITY, viewModel.currentState.selectedFeedbackTab)
        assertEquals(2.0, viewModel.currentState.cuisineRating, 0.0)
    }

    @Test
    fun `RateQuality intent updates cuisineRating and selectedFeedbackTab when aboutServiceQuality is false`() = runTest {
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(3.0, false))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(3.0, viewModel.currentState.cuisineRating, 0.0)
        assertEquals(FeedbackType.CUISINE_EXPERIENCE, viewModel.currentState.selectedFeedbackTab)
        assertEquals(2.0, viewModel.currentState.serviceRating, 0.0)
    }

    // ── ClearFeedback ─────────────────────────────────────────────────────────

    @Test
    fun `ClearFeedback intent resets state to defaults`() = runTest {
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Some comment", true))
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Other comment", false))
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(5.0, true))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onIntent(FeedbackContract.Intent.ClearFeedback)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("", viewModel.currentState.reservationId)
        assertEquals("", viewModel.currentState.serviceComment)
        assertEquals("", viewModel.currentState.cuisineComment)
        assertNull(viewModel.currentState.token)
        assertEquals(FeedbackType.SERVICE_QUALITY, viewModel.currentState.selectedFeedbackTab)
        assertEquals(false, viewModel.currentState.isUpdateMode)
        assertEquals(false, viewModel.currentState.isAnonymous)
        assertTrue(viewModel.currentState.suggestions.isEmpty())
    }

    // ── ReservationSelected ───────────────────────────────────────────────────

    @Test
    fun `ReservationSelected intent sets reservationId and updates waiterDetails on success`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(waiterDetails)

        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("res-001", viewModel.currentState.reservationId)
        assertEquals(false, viewModel.currentState.isAnonymous)
        assertEquals(waiterDetails, viewModel.currentState.waiterDetails)
    }

    @Test
    fun `ReservationSelected intent sets reservationId and keeps default waiterDetails on failure`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns
            Result.failure(AppException.HttpException(404))

        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("res-001", viewModel.currentState.reservationId)
        assertEquals(WaiterDetailsModel.EMPTY, viewModel.currentState.waiterDetails)
    }

    // ── AnonymousFeedbackReceived ─────────────────────────────────────────────

    @Test
    fun `AnonymousFeedbackReceived intent sets isAnonymous token and reservationId then loads waiter details`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(waiterDetails)

        viewModel.onIntent(FeedbackContract.Intent.AnonymousFeedbackReceived("res-001", "token-xyz"))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("res-001", viewModel.currentState.reservationId)
        assertEquals("token-xyz", viewModel.currentState.token)
        assertEquals(true, viewModel.currentState.isAnonymous)
        assertEquals(false, viewModel.currentState.isUpdateMode)
        assertEquals(waiterDetails, viewModel.currentState.waiterDetails)
    }

    // ── GetReservationFeedback ────────────────────────────────────────────────

    @Test
    fun `GetReservationFeedback intent sets isUpdateMode and populates service feedback state on success`() = runTest {
        val feedback = FeedbackDetailModel(
            feedbackId = "f-1",
            serviceRating = 4.5,
            serviceComment = "Good service",
            cuisineRating = 3.0,
            cuisineComment = "Average food",
            createdAt = "2024-01-01",
            waiterDetails = waiterDetails
        )
        coEvery { getReservationFeedbackUseCase(any()) } returns Result.success(feedback)

        viewModel.onIntent(FeedbackContract.Intent.GetReservationFeedback("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(true, viewModel.currentState.isUpdateMode)
        assertEquals("res-001", viewModel.currentState.reservationId)
        assertEquals("Good service", viewModel.currentState.serviceComment)
        assertEquals(4.5, viewModel.currentState.serviceRating, 0.0)
        assertEquals(waiterDetails, viewModel.currentState.waiterDetails)
    }

    @Test
    fun `GetReservationFeedback intent populates cuisine feedback state on success`() = runTest {
        val feedback = FeedbackDetailModel(
            feedbackId = "f-2",
            serviceRating = 3.0,
            serviceComment = "",
            cuisineRating = 5.0,
            cuisineComment = "Tasty food",
            createdAt = "2024-01-01",
            waiterDetails = WaiterDetailsModel.EMPTY
        )
        coEvery { getReservationFeedbackUseCase(any()) } returns Result.success(feedback)

        viewModel.onIntent(FeedbackContract.Intent.GetReservationFeedback("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Tasty food", viewModel.currentState.cuisineComment)
        assertEquals(5.0, viewModel.currentState.cuisineRating, 0.0)
    }

    // ── SubmitFeedback (non-anonymous) ────────────────────────────────────────

    @Test
    fun `SubmitFeedback intent sends FeedbackSubmitted effect and clears state on success`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitFeedbackUseCase(any()) } returns Result.success(Unit)
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.effect.test {
            viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
            testDispatcher.scheduler.advanceUntilIdle()

            assertEquals(FeedbackContract.Effect.FeedbackSubmitted, awaitItem())
            assertEquals("", viewModel.currentState.reservationId)
            assertEquals(false, viewModel.currentState.isUpdateMode)
            assertEquals("", viewModel.currentState.serviceComment)
            assertEquals("", viewModel.currentState.cuisineComment)
        }
        coVerify(exactly = 1) { submitFeedbackUseCase(any()) }
        coVerify(exactly = 0) { submitAnonymousFeedbackUseCase(any()) }
    }

    @Test
    fun `SubmitFeedback intent does not send effect on failure`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitFeedbackUseCase(any()) } returns
            Result.failure(AppException.HttpException(500, "Server error"))
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.effect.test {
            viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
            assertEquals("res-001", viewModel.currentState.reservationId)
        }
    }

    @Test
    fun `SubmitFeedback intent sets suggestions in state on profanity failure`() = runTest {
        val suggestions = listOf("The waiter was not very attentive.")
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitFeedbackUseCase(any()) } returns Result.failure(
            AppException.HttpException(code = 400, errorBody = "contains profanity", suggestions = suggestions)
        )
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(suggestions, viewModel.currentState.suggestions)
    }

    // ── SubmitFeedback (anonymous) ────────────────────────────────────────────

    @Test
    fun `SubmitFeedback intent calls anonymous use case and sends effect when isAnonymous is true`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitAnonymousFeedbackUseCase(any()) } returns Result.success(Unit)
        viewModel.onIntent(FeedbackContract.Intent.AnonymousFeedbackReceived("res-001", "token-xyz"))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.effect.test {
            viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
            testDispatcher.scheduler.advanceUntilIdle()

            assertEquals(FeedbackContract.Effect.FeedbackSubmitted, awaitItem())
        }
        coVerify(exactly = 1) { submitAnonymousFeedbackUseCase(any()) }
        coVerify(exactly = 0) { submitFeedbackUseCase(any()) }
    }

    @Test
    fun `SubmitFeedback intent calls anonymous use case with correct params`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitAnonymousFeedbackUseCase(any()) } returns Result.success(Unit)
        viewModel.onIntent(FeedbackContract.Intent.AnonymousFeedbackReceived("res-001", "token-xyz"))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify {
            submitAnonymousFeedbackUseCase(
                match { it.reservationId == "res-001" && it.token == "token-xyz" }
            )
        }
    }

    // ── UpdateFeedback ────────────────────────────────────────────────────────

    @Test
    fun `UpdateFeedback intent sends FeedbackSubmitted effect and clears state on success`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { getReservationFeedbackUseCase(any()) } returns Result.success(defaultFeedbackModel)
        coEvery { updateReservationFeedbackUseCase(any()) } returns Result.success(Unit)
        viewModel.onIntent(FeedbackContract.Intent.GetReservationFeedback("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.effect.test {
            viewModel.onIntent(FeedbackContract.Intent.UpdateFeedback)
            testDispatcher.scheduler.advanceUntilIdle()

            assertEquals(FeedbackContract.Effect.FeedbackSubmitted, awaitItem())
            assertEquals("", viewModel.currentState.reservationId)
            assertEquals(false, viewModel.currentState.isUpdateMode)
        }
        coVerify(exactly = 1) { updateReservationFeedbackUseCase(any()) }
    }

    @Test
    fun `UpdateFeedback intent does not send effect on failure`() = runTest {
        coEvery { updateReservationFeedbackUseCase(any()) } returns
            Result.failure(AppException.HttpException(404, "Not found"))

        viewModel.effect.test {
            viewModel.onIntent(FeedbackContract.Intent.UpdateFeedback)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
        }
    }

    @Test
    fun `UpdateFeedback intent sets suggestions in state on profanity failure`() = runTest {
        val suggestions = listOf("The service was not satisfactory.")
        coEvery { updateReservationFeedbackUseCase(any()) } returns Result.failure(
            AppException.HttpException(code = 400, errorBody = "contains profanity", suggestions = suggestions)
        )

        viewModel.onIntent(FeedbackContract.Intent.UpdateFeedback)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(suggestions, viewModel.currentState.suggestions)
    }

    // ── createFeedbackRequest ─────────────────────────────────────────────────

    @Test
    fun `SubmitFeedback passes current comments and ratings in request`() = runTest {
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitFeedbackUseCase(any()) } returns Result.success(Unit)
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Great staff", true))
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Delicious", false))
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(5.0, true))
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(4.0, false))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify {
            submitFeedbackUseCase(
                match { params ->
                    params.feedbacks.serviceComment == "Great staff" &&
                    params.feedbacks.serviceRating == 5.0 &&
                    params.feedbacks.cuisineComment == "Delicious" &&
                    params.feedbacks.cuisineRating == 4.0
                }
            )
        }
    }
}
