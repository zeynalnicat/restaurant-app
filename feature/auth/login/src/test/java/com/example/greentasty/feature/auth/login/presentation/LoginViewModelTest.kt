package com.example.greentasty.feature.auth.login.presentation

import app.cash.turbine.test
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.auth.login.domain.usecase.LoginAsGuestUseCase
import com.example.greentasty.feature.auth.login.domain.usecase.LoginUseCase
import com.example.greentasty.feature.auth.login.domain.usecase.LoginWithGoogleUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val loginUseCase: LoginUseCase = mockk()
    private val loginAsGuestUseCase: LoginAsGuestUseCase = mockk()
    private val loginWithGoogleUseCase: LoginWithGoogleUseCase = mockk()
    private lateinit var viewModel: LoginViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel(
            loginUseCase = loginUseCase,
            loginAsUseCase = loginAsGuestUseCase,
            loginWithGoogleUseCase = loginWithGoogleUseCase
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `EmailChanged intent updates state`() = runTest {
        val email = "test@example.com"
        viewModel.onIntent(LoginContract.Intent.EmailChanged(email))
        
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(email, viewModel.currentState.email)
        assertEquals(null, viewModel.currentState.emailFieldError)
        assertEquals(null, viewModel.currentState.errorMessage)
    }

    @Test
    fun `PasswordChanged intent updates state`() = runTest {
        val password = "password123"
        viewModel.onIntent(LoginContract.Intent.PasswordChanged(password))
        
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(password, viewModel.currentState.password)
        assertEquals(null, viewModel.currentState.passwordFieldError)
        assertEquals(null, viewModel.currentState.errorMessage)
    }

    @Test
    fun `Login intent with invalid email sets error`() = runTest {
        viewModel.onIntent(LoginContract.Intent.EmailChanged("invalid-email"))
        viewModel.onIntent(LoginContract.Intent.Login)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(AppErrors.INVALID_EMAIL, viewModel.currentState.emailFieldError)
        assertEquals(false, viewModel.currentState.isLoading)
    }

    @Test
    fun `Login intent success updates state and sends effect`() = runTest {
        val email = "test@example.com"
        val password = "Password123!"
        
        coEvery { loginUseCase(any()) } returns Result.success(Unit)

        viewModel.onIntent(LoginContract.Intent.EmailChanged(email))
        viewModel.onIntent(LoginContract.Intent.PasswordChanged(password))
        
        viewModel.effect.test {
            viewModel.onIntent(LoginContract.Intent.Login)
            testDispatcher.scheduler.advanceUntilIdle()
            
            assertEquals(LoginContract.Effect.LoginSuccess, awaitItem())
            assertEquals(false, viewModel.currentState.isLoading)
            assertEquals(null, viewModel.currentState.errorMessage)
        }
    }

    @Test
    fun `LoginWithGoogle intent sends LaunchGoogleLogin effect`() = runTest {
        viewModel.effect.test {
            viewModel.onIntent(LoginContract.Intent.LoginWithGoogle)
            assertEquals(LoginContract.Effect.LaunchGoogleLogin, awaitItem())
        }
    }

    @Test
    fun `GoogleTokenReceived intent success updates state and sends effect`() = runTest {
        val token = "google-id-token"
        coEvery { loginWithGoogleUseCase(any()) } returns Result.success(Unit)

        viewModel.effect.test {
            viewModel.onIntent(LoginContract.Intent.GoogleTokenReceived(token))
            testDispatcher.scheduler.advanceUntilIdle()

            assertEquals(LoginContract.Effect.LoginSuccess, awaitItem())
            assertEquals(false, viewModel.currentState.isLoading)
            assertEquals(null, viewModel.currentState.errorMessage)
        }
    }

    @Test
    fun `GoogleTokenReceived intent failure updates error message`() = runTest {
        val token = "google-id-token"
        val errorMsg = "Google Sign In Failed"
        coEvery { loginWithGoogleUseCase(any()) } returns Result.failure(Exception(errorMsg))

        viewModel.onIntent(LoginContract.Intent.GoogleTokenReceived(token))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(errorMsg.ui(), viewModel.currentState.errorMessage)
        assertEquals(false, viewModel.currentState.isLoading)
    }

    @Test
    fun `GoogleLoginFailed intent updates error message`() = runTest {
        val errorMsg = "User cancelled"
        viewModel.onIntent(LoginContract.Intent.GoogleLoginFailed(errorMsg))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(errorMsg.ui(), viewModel.currentState.errorMessage)
        assertEquals(false, viewModel.currentState.isLoading)
    }

    @Test
    fun `LoginAsGuest intent success sends effect`() = runTest {
        coEvery { loginAsGuestUseCase(Unit) } returns Result.success(Unit)

        viewModel.effect.test {
            viewModel.onIntent(LoginContract.Intent.LoginAsGuest)
            testDispatcher.scheduler.advanceUntilIdle()
            assertEquals(LoginContract.Effect.LoginSuccess, awaitItem())
        }
    }
}
