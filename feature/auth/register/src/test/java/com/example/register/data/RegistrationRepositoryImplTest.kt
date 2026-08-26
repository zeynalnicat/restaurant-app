package com.example.register.data

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.register.domain.CaptchaModel
import com.example.register.domain.ResendVerificationCodeResult
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class RegistrationRepositoryImplTest {

    private val api: RegistrationApi = mockk()
    private lateinit var repository: RegistrationRepositoryImpl

    @Before
    fun setUp() {
        repository = RegistrationRepositoryImpl(api)
    }

    @Test
    fun `getCaptcha success should return CaptchaModel`() = runTest {
        val dto = CaptchaResponseDto(captchaId = "id1", imageBase64 = "base64")
        coEvery { api.getCaptcha() } returns NetworkResult.Success(dto)

        val result = repository.getCaptcha()

        assertTrue(result.isSuccess)
        assertEquals("id1", result.getOrNull()?.captchaId)
    }

    @Test
    fun `signUp success should return Unit`() = runTest {
        coEvery { api.signUp(any(), any(), any(), any(), any(), any()) } returns NetworkResult.Success(Unit)

        val result = repository.signUp("First", "Last", "e@m.com", "pass", "cid", "ans")

        assertTrue(result.isSuccess)
    }

    @Test
    fun `confirmSignUp success should return Unit`() = runTest {
        coEvery { api.confirmSignUp(any(), any()) } returns NetworkResult.Success(Unit)

        val result = repository.confirmSignUp("e@m.com", "123456")

        assertTrue(result.isSuccess)
    }

    @Test
    fun `resendVerificationCode success should return result`() = runTest {
        val dto = ResendVerificationCodeResponseDto(message = "Success", resendAfterSeconds = 60, codeExpiresInMinutes = 5)
        coEvery { api.resendVerificationCode(any()) } returns NetworkResult.Success(dto)

        val result = repository.resendVerificationCode("e@m.com")

        assertTrue(result.isSuccess)
        assertEquals(60, result.getOrNull()?.resendAfterSeconds)
    }

    @Test
    fun `api failure should throw HttpException`() = runTest {
        coEvery { api.getCaptcha() } returns NetworkResult.Failure("Error", 400)

        val result = repository.getCaptcha()

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.HttpException)
    }
}
