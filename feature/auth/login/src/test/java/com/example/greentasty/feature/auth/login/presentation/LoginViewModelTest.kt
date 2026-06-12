package com.example.greentasty.feature.auth.login.presentation

import app.cash.turbine.test
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.auth.login.domain.usecase.LoginUseCase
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
    private lateinit var viewModel: LoginViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel(loginUseCase)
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
        assertEquals("", viewModel.currentState.emailFieldError)
        assertEquals("", viewModel.currentState.errorMessage)
    }

    @Test
    fun `PasswordChanged intent updates state`() = runTest {
        val password = "password123"
        viewModel.onIntent(LoginContract.Intent.PasswordChanged(password))
        
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(password, viewModel.currentState.password)
        assertEquals("", viewModel.currentState.passwordFieldError)
        assertEquals("", viewModel.currentState.errorMessage)
    }

    @Test
    fun `Login intent with empty email and password sets errors`() = runTest {
        coEvery { loginUseCase(any()) } returns Result.success(Unit)

        viewModel.onIntent(LoginContract.Intent.Login)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(AppErrors.emailRequired, viewModel.currentState.emailFieldError)
        assertEquals(AppErrors.passwordRequired, viewModel.currentState.passwordFieldError)
    }

    @Test
    fun `Login intent success updates state and sends effect`() = runTest {
        val email = "test@example.com"
        val password = "password123"
        
        coEvery { loginUseCase(any()) } returns Result.success(Unit)

        viewModel.onIntent(LoginContract.Intent.EmailChanged(email))
        viewModel.onIntent(LoginContract.Intent.PasswordChanged(password))
        
        viewModel.effect.test {
            viewModel.onIntent(LoginContract.Intent.Login)
            testDispatcher.scheduler.advanceUntilIdle()
            
            assertEquals(LoginContract.Effect.LoginSuccess, awaitItem())
            assertEquals(false, viewModel.currentState.isLoading)
            assertEquals("", viewModel.currentState.errorMessage)
        }
    }

    @Test
    fun `Login intent failure updates error message state`() = runTest {
        val email = "test@example.com"
        val password = "password123"
        val errorMessage = "Invalid credentials"
        
        coEvery { loginUseCase(any()) } returns Result.failure(Exception(errorMessage))

        viewModel.onIntent(LoginContract.Intent.EmailChanged(email))
        viewModel.onIntent(LoginContract.Intent.PasswordChanged(password))
        
        viewModel.onIntent(LoginContract.Intent.Login)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(errorMessage, viewModel.currentState.errorMessage)
        assertEquals(false, viewModel.currentState.isLoading)
    }
}
