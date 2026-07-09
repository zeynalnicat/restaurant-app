package com.example.greentasty.feature.dashboard.shared.presentation

import app.cash.turbine.test
import com.example.greentasty.core.common.AppException
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.usecase.GetReservationFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.GetReservationWaiterDetailsUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.SubmitAnonymousFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.SubmitFeedbackUseCase
import com.example.greentasty.feature.dashboard.shared.domain.usecase.UpdateReservationFeedbackUseCase
import com.example.greentasty.core.common.manager.SuccessManager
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
        coEvery { SuccessManager.emitSuccess(any()) } just Runs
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
        Dispatchers.resetMain()
    }

    private val waiterDetails = WaiterDetailsModel(
        waiterId = "w-1",
        firstName = "John",
        lastName = "Doe",
        imageUrl = "https://img.example.com/waiter.jpg",
        rating = 4.8
    )

    // ── FeedbackTypeChanged ───────────────────────────────────────────────────

    @Test
    fun `FeedbackTypeChanged intent updates selectedFeedbackTab`() = runTest {
        // Arrange — initial tab is SERVICE_QUALITY

        // Act
        viewModel.onIntent(FeedbackContract.Intent.FeedbackTypeChanged(FeedbackType.CUISINE_EXPERIENCE))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals(FeedbackType.CUISINE_EXPERIENCE, viewModel.currentState.selectedFeedbackTab)
    }

    // ── FeedbackCommentChanged ────────────────────────────────────────────────

    @Test
    fun `FeedbackCommentChanged intent updates serviceComment when aboutServiceQuality is true`() = runTest {
        // Arrange — no setup needed

        // Act
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Excellent service", true))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals("Excellent service", viewModel.currentState.serviceComment)
        assertEquals("", viewModel.currentState.cuisineComment)
    }

    @Test
    fun `FeedbackCommentChanged intent updates cuisineComment when aboutServiceQuality is false`() = runTest {
        // Arrange — no setup needed

        // Act
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Tasty food", false))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals("Tasty food", viewModel.currentState.cuisineComment)
        assertEquals("", viewModel.currentState.serviceComment)
    }

    // ── RateQuality ───────────────────────────────────────────────────────────

    @Test
    fun `RateQuality intent updates serviceRating and selectedFeedbackTab when aboutServiceQuality is true`() = runTest {
        // Arrange — no setup needed

        // Act
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(4.5, true))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals(4.5, viewModel.currentState.serviceRating, 0.0)
        assertEquals(FeedbackType.SERVICE_QUALITY, viewModel.currentState.selectedFeedbackTab)
        assertEquals(2.0, viewModel.currentState.cuisineRating, 0.0)
    }

    @Test
    fun `RateQuality intent updates cuisineRating and selectedFeedbackTab when aboutServiceQuality is false`() = runTest {
        // Arrange — no setup needed

        // Act
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(3.0, false))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals(3.0, viewModel.currentState.cuisineRating, 0.0)
        assertEquals(FeedbackType.CUISINE_EXPERIENCE, viewModel.currentState.selectedFeedbackTab)
        assertEquals(2.0, viewModel.currentState.serviceRating, 0.0)
    }

    // ── ClearFeedback ─────────────────────────────────────────────────────────

    @Test
    fun `ClearFeedback intent resets state to defaults`() = runTest {
        // Arrange — set some state first
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Some comment", true))
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Other comment", false))
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(5.0, true))
        testDispatcher.scheduler.advanceUntilIdle()

        // Act
        viewModel.onIntent(FeedbackContract.Intent.ClearFeedback)
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals("", viewModel.currentState.reservationId)
        assertEquals("", viewModel.currentState.serviceComment)
        assertEquals("", viewModel.currentState.cuisineComment)
        assertNull(viewModel.currentState.token)
        assertEquals(FeedbackType.SERVICE_QUALITY, viewModel.currentState.selectedFeedbackTab)
        assertEquals(false, viewModel.currentState.isUpdateMode)
        assertEquals(false, viewModel.currentState.isAnonymous)
    }

    // ── ReservationSelected ───────────────────────────────────────────────────

    @Test
    fun `ReservationSelected intent sets reservationId and updates waiterDetails on success`() = runTest {
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(waiterDetails)

        // Act
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals("res-001", viewModel.currentState.reservationId)
        assertEquals(false, viewModel.currentState.isAnonymous)
        assertEquals(waiterDetails, viewModel.currentState.waiterDetails)
    }

    @Test
    fun `ReservationSelected intent sets reservationId and keeps default waiterDetails on failure`() = runTest {
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns
            Result.failure(AppException.HttpException(404))

        // Act
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals("res-001", viewModel.currentState.reservationId)
        assertEquals(WaiterDetailsModel.EMPTY, viewModel.currentState.waiterDetails)
    }

    // ── AnonymousFeedbackReceived ─────────────────────────────────────────────

    @Test
    fun `AnonymousFeedbackReceived intent sets isAnonymous token and reservationId then loads waiter details`() = runTest {
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(waiterDetails)

        // Act
        viewModel.onIntent(FeedbackContract.Intent.AnonymousFeedbackReceived("res-001", "token-xyz"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals("res-001", viewModel.currentState.reservationId)
        assertEquals("token-xyz", viewModel.currentState.token)
        assertEquals(true, viewModel.currentState.isAnonymous)
        assertEquals(false, viewModel.currentState.isUpdateMode)
        assertEquals(waiterDetails, viewModel.currentState.waiterDetails)
    }

    // ── GetReservationFeedback ────────────────────────────────────────────────

    @Test
    fun `GetReservationFeedback intent sets isUpdateMode and populates service feedback state on success`() = runTest {
        // Arrange
        val feedbacks = listOf(
            FeedbackDetailModel(
                feedbackId = "f-1",
                type = FeedbackType.SERVICE_QUALITY,
                comment = "Good service",
                rating = 4.5,
                createdAt = "2024-01-01",
                waiterDetails = waiterDetails
            )
        )
        coEvery { getReservationFeedbackUseCase(any()) } returns Result.success(feedbacks)

        // Act
        viewModel.onIntent(FeedbackContract.Intent.GetReservationFeedback("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals(true, viewModel.currentState.isUpdateMode)
        assertEquals("res-001", viewModel.currentState.reservationId)
        assertEquals("Good service", viewModel.currentState.serviceComment)
        assertEquals(4.5, viewModel.currentState.serviceRating, 0.0)
        assertEquals(waiterDetails, viewModel.currentState.waiterDetails)
    }

    @Test
    fun `GetReservationFeedback intent populates cuisine feedback state on success`() = runTest {
        // Arrange
        val feedbacks = listOf(
            FeedbackDetailModel(
                feedbackId = "f-2",
                type = FeedbackType.CUISINE_EXPERIENCE,
                comment = "Tasty food",
                rating = 5.0,
                createdAt = "2024-01-01",
                waiterDetails = WaiterDetailsModel.EMPTY
            )
        )
        coEvery { getReservationFeedbackUseCase(any()) } returns Result.success(feedbacks)

        // Act
        viewModel.onIntent(FeedbackContract.Intent.GetReservationFeedback("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assertEquals("Tasty food", viewModel.currentState.cuisineComment)
        assertEquals(5.0, viewModel.currentState.cuisineRating, 0.0)
    }

    // ── SubmitFeedback (non-anonymous) ────────────────────────────────────────

    @Test
    fun `SubmitFeedback intent sends FeedbackSubmitted effect and clears state on success`() = runTest {
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitFeedbackUseCase(any()) } returns Result.success(Unit)
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Act + Assert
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
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitFeedbackUseCase(any()) } returns
            Result.failure(AppException.HttpException(500, "Server error"))
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Act + Assert
        viewModel.effect.test {
            viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
            assertEquals("res-001", viewModel.currentState.reservationId)
        }
    }

    // ── SubmitFeedback (anonymous) ────────────────────────────────────────────

    @Test
    fun `SubmitFeedback intent calls anonymous use case and sends effect when isAnonymous is true`() = runTest {
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitAnonymousFeedbackUseCase(any()) } returns Result.success("Thank you")
        viewModel.onIntent(FeedbackContract.Intent.AnonymousFeedbackReceived("res-001", "token-xyz"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Act + Assert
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
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitAnonymousFeedbackUseCase(any()) } returns Result.success(null)
        viewModel.onIntent(FeedbackContract.Intent.AnonymousFeedbackReceived("res-001", "token-xyz"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Act
        viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        coVerify {
            submitAnonymousFeedbackUseCase(
                match { it.reservationId == "res-001" && it.token == "token-xyz" }
            )
        }
    }

    // ── UpdateFeedback ────────────────────────────────────────────────────────

    @Test
    fun `UpdateFeedback intent sends FeedbackSubmitted effect and clears state on success`() = runTest {
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { getReservationFeedbackUseCase(any()) } returns Result.success(emptyList())
        coEvery { updateReservationFeedbackUseCase(any()) } returns Result.success(Unit)
        viewModel.onIntent(FeedbackContract.Intent.GetReservationFeedback("res-001"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Act + Assert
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
        // Arrange
        coEvery { updateReservationFeedbackUseCase(any()) } returns
            Result.failure(AppException.HttpException(404, "Not found"))

        // Act + Assert
        viewModel.effect.test {
            viewModel.onIntent(FeedbackContract.Intent.UpdateFeedback)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
        }
    }

    // ── createFeedbackRequest ─────────────────────────────────────────────────

    @Test
    fun `SubmitFeedback passes current comments and ratings in request`() = runTest {
        // Arrange
        coEvery { getFeedbackDetailsUseCase(any()) } returns Result.success(WaiterDetailsModel.EMPTY)
        coEvery { submitFeedbackUseCase(any()) } returns Result.success(Unit)
        viewModel.onIntent(FeedbackContract.Intent.ReservationSelected("res-001"))
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Great staff", true))
        viewModel.onIntent(FeedbackContract.Intent.FeedbackCommentChanged("Delicious", false))
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(5.0, true))
        viewModel.onIntent(FeedbackContract.Intent.RateQuality(4.0, false))
        testDispatcher.scheduler.advanceUntilIdle()

        // Act
        viewModel.onIntent(FeedbackContract.Intent.SubmitFeedback)
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        coVerify {
            submitFeedbackUseCase(
                match { params ->
                    val feedbacks = params.feedbacks.feedbacks
                    feedbacks.any { it.type == FeedbackType.SERVICE_QUALITY && it.description == "Great staff" && it.rating == 5.0 } &&
                    feedbacks.any { it.type == FeedbackType.CUISINE_EXPERIENCE && it.description == "Delicious" && it.rating == 4.0 }
                }
            )
        }
    }
}
