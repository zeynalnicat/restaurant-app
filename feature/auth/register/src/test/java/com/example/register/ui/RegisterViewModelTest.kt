package com.example.register.ui

import app.cash.turbine.test
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.UiText
import com.example.register.domain.CaptchaModel
import com.example.register.domain.GetCaptchaUseCase
import com.example.register.domain.SignUpUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RegisterViewModelTest {

    private val signUpUseCase: SignUpUseCase = mockk()
    private val getCaptchaUseCase: GetCaptchaUseCase = mockk()
    private lateinit var viewModel: RegisterViewModel
    private val testDispatcher = UnconfinedTestDispatcher()

    private val mockCaptcha = CaptchaModel(
        captchaId = "id123",
        imageBase64 = "base64data"
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        // Default success for init { loadCaptcha() }
        coEvery { getCaptchaUseCase(Unit) } returns Result.success(mockCaptcha)
        viewModel = RegisterViewModel(signUpUseCase, getCaptchaUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init loads captcha successfully`() = runTest(testDispatcher) {
        assertEquals("id123", viewModel.currentState.captchaId)
        assertEquals("base64data", viewModel.currentState.captchaImageBase64)
    }

    @Test
    fun `OnCreateAccountClicked success navigates to verification`() = runTest(testDispatcher) {
        coEvery { signUpUseCase(any()) } returns Result.success(Unit)
        
        viewModel.onIntent(RegistrationContract.Event.EmailChanged("test@test.com"))

        viewModel.effect.test {
            viewModel.onIntent(RegistrationContract.Event.OnCreateAccountClicked)
            val effect = awaitItem()
            assertTrue(effect is RegistrationContract.Effect.NavigateToVerification)
            assertEquals("test@test.com", (effect as RegistrationContract.Effect.NavigateToVerification).email)
        }
    }

    @Test
    fun `INVALID_CAPTCHA error clears answer and reloads captcha`() = runTest(testDispatcher) {
        val captchaError = AppException.HttpException(
            code = 400,
            identifier = "INVALID_CAPTCHA",
            customUiText = UiText.DynamicString("Invalid Captcha")
        )
        coEvery { signUpUseCase(any()) } returns Result.failure(captchaError)
        
        val newCaptcha = CaptchaModel("newId", "newData")
        coEvery { getCaptchaUseCase(Unit) } returns Result.success(newCaptcha)

        viewModel.onIntent(RegistrationContract.Event.CaptchaAnswerChanged("wrong"))
        
        viewModel.onIntent(RegistrationContract.Event.OnCreateAccountClicked)

        assertEquals("", viewModel.currentState.captchaAnswer)
        assertEquals("newId", viewModel.currentState.captchaId)
        assertEquals("Invalid Captcha", (viewModel.currentState.captchaError as UiText.DynamicString).value)
    }

    @Test
    fun `isAccountAlreadyExists error sets email error in state`() = runTest(testDispatcher) {
        val conflictError = AppException.HttpException(
            code = 409, // Our fix: 409 is now isAccountAlreadyExists
            customUiText = UiText.DynamicString("Email exists")
        )
        coEvery { signUpUseCase(any()) } returns Result.failure(conflictError)

        viewModel.onIntent(RegistrationContract.Event.OnCreateAccountClicked)

        assertEquals("Email exists", (viewModel.currentState.emailError as UiText.DynamicString).value)
    }

    private fun assertTrue(actual: Boolean) {
        org.junit.Assert.assertTrue(actual)
    }
}
