package com.example.register.ui

import app.cash.turbine.test
import com.example.register.domain.ConfirmSignUpUseCase
import com.example.register.domain.ResendVerificationCodeResult
import com.example.register.domain.ResendVerificationCodeUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class VerifyRegistrationViewModelTest {

    private val confirmUseCase: ConfirmSignUpUseCase = mockk()
    private val resendUseCase: ResendVerificationCodeUseCase = mockk()
    private lateinit var viewModel: VerifyRegistrationViewModel
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = VerifyRegistrationViewModel(TEST_EMAIL, confirmUseCase, resendUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state has correct email, 60-second timer, and resend disabled`() =
        runTest(testDispatcher) {
            assertEquals(TEST_EMAIL, viewModel.currentState.email)
            assertEquals("", viewModel.currentState.code)
            assertEquals(60, viewModel.currentState.resendAfterSeconds)
            assertFalse(viewModel.currentState.isResendEnabled)
        }

    @Test
    fun `CodeChanged updates code in state`() = runTest(testDispatcher) {
        viewModel.onIntent(VerifyRegistrationContract.Event.CodeChanged("123456"))

        assertEquals("123456", viewModel.currentState.code)
    }

    @Test
    fun `OnContinueClicked success emits NavigateToLogin effect`() = runTest(testDispatcher) {
        coEvery { confirmUseCase(any()) } returns Result.success(Unit)

        viewModel.effect.test {
            viewModel.onIntent(VerifyRegistrationContract.Event.OnContinueClicked)
            assertEquals(VerifyRegistrationContract.Effect.NavigateToLogin, awaitItem())
        }
    }

    @Test
    fun `OnContinueClicked failure does not emit any effect`() = runTest(testDispatcher) {
        coEvery { confirmUseCase(any()) } returns Result.failure(Exception("Invalid code"))

        viewModel.effect.test {
            viewModel.onIntent(VerifyRegistrationContract.Event.OnContinueClicked)
            expectNoEvents()
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnResendClicked success restarts timer with server-provided seconds`() =
        runTest(testDispatcher) {
            coEvery { resendUseCase(any()) } returns Result.success(
                ResendVerificationCodeResult(resendAfterSeconds = 45)
            )

            viewModel.onIntent(VerifyRegistrationContract.Event.OnResendClicked)

            // startTimer(45) sets state synchronously before the first delay fires
            assertEquals(45, viewModel.currentState.resendAfterSeconds)
            assertFalse(viewModel.currentState.isResendEnabled)
        }

    @Test
    fun `OnResendClicked failure leaves timer unchanged`() = runTest(testDispatcher) {
        coEvery { resendUseCase(any()) } returns Result.failure(Exception("Network error"))

        viewModel.onIntent(VerifyRegistrationContract.Event.OnResendClicked)

        assertEquals(60, viewModel.currentState.resendAfterSeconds)
        assertFalse(viewModel.currentState.isResendEnabled)
    }

    @Test
    fun `timer decrements resendAfterSeconds by one each second`() = runTest(testDispatcher) {
        advanceTimeBy(1_001)
        assertEquals(59, viewModel.currentState.resendAfterSeconds)

        advanceTimeBy(1_001)
        assertEquals(58, viewModel.currentState.resendAfterSeconds)
    }

    @Test
    fun `timer reaches zero after 60 seconds and enables resend`() = runTest(testDispatcher) {
        advanceTimeBy(60_001)

        assertEquals(0, viewModel.currentState.resendAfterSeconds)
        assertTrue(viewModel.currentState.isResendEnabled)
    }

    @Test
    fun `resend after partial timer resets countdown to server-provided value`() =
        runTest(testDispatcher) {
            coEvery { resendUseCase(any()) } returns Result.success(
                ResendVerificationCodeResult(resendAfterSeconds = 30)
            )

            advanceTimeBy(20_001)
            assertEquals(40, viewModel.currentState.resendAfterSeconds)

            viewModel.onIntent(VerifyRegistrationContract.Event.OnResendClicked)
            assertEquals(30, viewModel.currentState.resendAfterSeconds)
        }

    companion object {
        private const val TEST_EMAIL = "test@example.com"
    }
}
