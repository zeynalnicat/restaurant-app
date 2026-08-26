package com.example.greentasty.feature.auth.login.data

import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.core.database.UserPreferencesDataSource
import com.example.greentasty.core.network.clearTokens
import com.example.greentasty.feature.auth.login.data.model.LoginResponseModel
import com.example.greentasty.feature.auth.login.data.network.LoginApi
import com.example.greentasty.feature.auth.login.domain.LoginError
import io.ktor.client.HttpClient
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LoginRepositoryImplTest {

    private val loginApi: LoginApi = mockk()
    private val tokenStorage: TokenStorage = mockk(relaxed = true)
    private val userPreferencesDataSource: UserPreferencesDataSource = mockk(relaxed = true)
    private val httpClient: HttpClient = mockk(relaxed = true)
    
    private lateinit var repository: LoginRepositoryImpl

    @Before
    fun setUp() {
        mockkStatic("com.example.greentasty.core.network.HttpClientExtKt")
        every { httpClient.clearTokens() } returns Unit

        repository = LoginRepositoryImpl(
            loginApi,
            tokenStorage,
            userPreferencesDataSource,
            httpClient
        )
    }

    private val email = "test@example.com"
    private val password = "password123"
    private val successResponse = LoginResponseModel(
        username = "testuser",
        accessToken = "access_token",
        refreshToken = "refresh_token",
        role = "CUSTOMER",
        authProvider = "EMAIL"
    )

    @Test
    fun `login returns success when api returns success`() = runTest {
        coEvery { loginApi.login(email, password) } returns NetworkResult.Success(successResponse)

        val result = repository.login(email, password)

        assertTrue(result.isSuccess)
        coVerify { 
            tokenStorage.saveAccessToken("access_token")
            tokenStorage.saveRefreshToken("refresh_token")
            userPreferencesDataSource.setRole(AuthenticationRole.CUSTOMER)
            userPreferencesDataSource.setAuthProvider("EMAIL")
            httpClient.clearTokens()
        }
    }

    @Test
    fun `login returns failure when tokens are missing`() = runTest {
        val missingTokenResponse = successResponse.copy(accessToken = "")
        coEvery { loginApi.login(email, password) } returns NetworkResult.Success(missingTokenResponse)

        val result = repository.login(email, password)

        assertTrue("Expected failure due to missing tokens, but got success", result.isFailure)
        val error = result.exceptionOrNull()
        assertTrue("Expected LoginError.InvalidEmail (due to 403), but got $error", error is LoginError.InvalidEmail)
    }

    @Test
    fun `login returns InvalidCredentials when api returns 401 with identifier`() = runTest {
        coEvery { loginApi.login(email, password) } returns 
            NetworkResult.Failure("Invalid credentials", 401, identifier = "INVALID_CREDENTIALS")

        val result = repository.login(email, password)

        assertTrue(result.isFailure)
        assertEquals(LoginError.InvalidCredentials, result.exceptionOrNull())
    }

    @Test
    fun `login returns AccountNotVerified when codeText is ACCOUNT_NOT_VERIFIED`() = runTest {
        coEvery { loginApi.login(email, password) } returns 
            NetworkResult.Failure("Not verified", 400, code = "ACCOUNT_NOT_VERIFIED")

        val result = repository.login(email, password)

        assertTrue(result.isFailure)
        assertEquals(LoginError.AccountNotVerified, result.exceptionOrNull())
    }

    @Test
    fun `login returns InvalidEmail when code is 400`() = runTest {
        coEvery { loginApi.login(email, password) } returns 
            NetworkResult.Failure("Bad Request", 400)

        val result = repository.login(email, password)

        assertTrue(result.isFailure)
        assertEquals(LoginError.InvalidEmail, result.exceptionOrNull())
    }

    @Test
    fun `loginAsGuest sets guest role`() = runTest {
        val result = repository.loginAsGuest()

        assertTrue(result.isSuccess)
        coVerify { userPreferencesDataSource.setRole(AuthenticationRole.GUEST) }
    }

    @Test
    fun `loginWithGoogle returns success`() = runTest {
        val googleToken = "google_token"
        coEvery { loginApi.loginWithGoogle(googleToken) } returns NetworkResult.Success(successResponse)

        val result = repository.loginWithGoogle(googleToken)

        assertTrue(result.isSuccess)
        coVerify { 
            tokenStorage.saveAccessToken("access_token")
            userPreferencesDataSource.setAuthProvider("EMAIL")
            httpClient.clearTokens()
        }
    }

    @Test
    fun `login for waiter saves extra details`() = runTest {
        val waiterResponse = successResponse.copy(
            role = "WAITER",
            locationId = "loc-123",
            locationAddress = "Main St 1"
        )
        coEvery { loginApi.login(email, password) } returns NetworkResult.Success(waiterResponse)

        val result = repository.login(email, password)

        assertTrue(result.isSuccess)
        coVerify { 
            userPreferencesDataSource.setRole(AuthenticationRole.WAITER)
            userPreferencesDataSource.setWaiterUsername("testuser")
            userPreferencesDataSource.setWaiterLocationId("loc-123")
            userPreferencesDataSource.setLocationAddress("Main St 1")
        }
    }
}
