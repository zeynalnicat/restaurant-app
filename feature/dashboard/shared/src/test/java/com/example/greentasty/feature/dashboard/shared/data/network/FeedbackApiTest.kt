package com.example.greentasty.feature.dashboard.shared.data.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackTypeDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitAnonymousFeedbackResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitFeedbackRequestDetailDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.shared.data.model.WaiterDetailsResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FeedbackApiTest {

    private val json = Json { ignoreUnknownKeys = true; isLenient = true }
    private val jsonHeaders = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString())

    private fun buildClient(engine: MockEngine, expectSuccess: Boolean = true): HttpClient =
        HttpClient(engine) {
            install(ContentNegotiation) { json(json) }
            this.expectSuccess = expectSuccess
        }

    private val reservationId = "res-001"
    private val token = "anon-token-xyz"

    private val feedbackRequest = SubmitFeedbackRequestDto(
        feedbacks = listOf(
            SubmitFeedbackRequestDetailDto(
                type = FeedbackTypeDto.SERVICE_QUALITY,
                description = "Great service",
                rating = 4.5,
            )
        )
    )

    // ── fetchFeedbackDetails ──────────────────────────────────────────────────

    @Test
    fun `fetchFeedbackDetails returns waiter details on 200`() = runTest {
        // Arrange
        val engine = MockEngine { request ->
            assertEquals(
                ApiConstants.RESERVATIONS_WAITER_DETAIL.replace("{id}", reservationId),
                request.url.encodedPath
            )
            respond(
                content = """{"message":"OK","data":{"waiterId":"w-1","firstName":"John","lastName":"Doe","imageUrl":null,"rating":4.8}}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        val result: WaiterDetailsResponseDto? = api.fetchFeedbackDetails(reservationId)

        // Assert
        assertEquals("w-1", result?.waiterId)
        assertEquals("John", result?.firstName)
        assertEquals(4.8, result?.rating)
    }

    @Test
    fun `fetchFeedbackDetails returns null data when response body has null data field`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"Not Found","data":null}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        val result: WaiterDetailsResponseDto? = api.fetchFeedbackDetails(reservationId)

        // Assert
        assertNull(result)
    }

    @Test(expected = Exception::class)
    fun `fetchFeedbackDetails throws on 404 not found`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"Reservation not found"}""",
                status = HttpStatusCode.NotFound,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        api.fetchFeedbackDetails(reservationId)
    }

    @Test(expected = Exception::class)
    fun `fetchFeedbackDetails throws on 500 server error`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"Internal Server Error"}""",
                status = HttpStatusCode.InternalServerError,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        api.fetchFeedbackDetails(reservationId)
    }

    @Test(expected = java.io.IOException::class)
    fun `fetchFeedbackDetails throws IOException on network failure`() = runTest {
        // Arrange
        val engine = MockEngine { throw java.io.IOException("Network unreachable") }
        val api = FeedbackApi(buildClient(engine))

        // Act
        api.fetchFeedbackDetails(reservationId)
    }

    // ── submitFeedback ────────────────────────────────────────────────────────

    @Test
    fun `submitFeedback returns ApiResult with 200 status code on success`() = runTest {
        // Arrange
        val engine = MockEngine { request ->
            assertEquals(
                ApiConstants.RESERVATION_FEEDBACK.replace("{id}", reservationId),
                request.url.encodedPath
            )
            respond(
                content = """{"message":"Feedback submitted","data":null}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        val result: ApiResult<NetworkResponseModel<Unit>> = api.submitFeedback(reservationId, feedbackRequest)

        // Assert
        assertEquals(200, result.statusCode)
        assertEquals("Feedback submitted", result.body.message)
    }

    @Test
    fun `submitFeedback returns ApiResult with 400 status code on bad request`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"Invalid feedback data","data":null}""",
                status = HttpStatusCode.BadRequest,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine, expectSuccess = false))

        // Act
        val result: ApiResult<NetworkResponseModel<Unit>> = api.submitFeedback(reservationId, feedbackRequest)

        // Assert
        assertEquals(400, result.statusCode)
        assertEquals("Invalid feedback data", result.body.message)
    }

    @Test
    fun `submitFeedback returns ApiResult with 500 status code on server error`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"Internal Server Error","data":null}""",
                status = HttpStatusCode.InternalServerError,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine, expectSuccess = false))

        // Act
        val result: ApiResult<NetworkResponseModel<Unit>> = api.submitFeedback(reservationId, feedbackRequest)

        // Assert
        assertEquals(500, result.statusCode)
        assertEquals("Internal Server Error", result.body.message)
    }

    // ── updateFeedback ────────────────────────────────────────────────────────

    @Test
    fun `updateFeedback returns ApiResult with 200 status code on success`() = runTest {
        // Arrange
        val engine = MockEngine { request ->
            assertEquals(
                ApiConstants.RESERVATION_FEEDBACK.replace("{id}", reservationId),
                request.url.encodedPath
            )
            respond(
                content = """{"message":"Feedback updated","data":null}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        val result: ApiResult<NetworkResponseModel<Unit>> = api.updateFeedback(reservationId, feedbackRequest)

        // Assert
        assertEquals(200, result.statusCode)
        assertEquals("Feedback updated", result.body.message)
    }

    @Test
    fun `updateFeedback returns ApiResult with 404 status code when reservation not found`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"Reservation not found","data":null}""",
                status = HttpStatusCode.NotFound,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine, expectSuccess = false))

        // Act
        val result: ApiResult<NetworkResponseModel<Unit>> = api.updateFeedback(reservationId, feedbackRequest)

        // Assert
        assertEquals(404, result.statusCode)
        assertEquals("Reservation not found", result.body.message)
    }

    // ── getFeedback ───────────────────────────────────────────────────────────

    @Test
    fun `getFeedback returns list of feedback details on 200`() = runTest {
        // Arrange
        val engine = MockEngine { request ->
            assertEquals(
                ApiConstants.RESERVATION_FEEDBACK.replace("{id}", reservationId),
                request.url.encodedPath
            )
            respond(
                content = """{"message":"OK","data":[{"feedbackId":"f-1","type":"SERVICE_QUALITY","comment":"Good","rating":4.0,"createdAt":"2024-01-01"}]}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        val result: List<FeedbackDetailResponseDto>? = api.getFeedback(reservationId)

        // Assert
        assertEquals(1, result?.size)
        assertEquals("f-1", result?.first()?.feedbackId)
        assertEquals(FeedbackTypeDto.SERVICE_QUALITY, result?.first()?.type)
        assertEquals(4.0, result?.first()?.rating ?: 0.0, 0.0)
    }

    @Test
    fun `getFeedback returns empty list when data is empty array`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"OK","data":[]}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        val result: List<FeedbackDetailResponseDto>? = api.getFeedback(reservationId)

        // Assert
        assertEquals(0, result?.size)
    }

    @Test(expected = Exception::class)
    fun `getFeedback throws on 500 server error`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"Internal Server Error"}""",
                status = HttpStatusCode.InternalServerError,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        api.getFeedback(reservationId)
    }

    // ── submitAnonymousFeedback ───────────────────────────────────────────────

    @Test
    fun `submitAnonymousFeedback returns success ApiResult with redirectUrl on 200`() = runTest {
        // Arrange
        val engine = MockEngine { request ->
            assertEquals(
                ApiConstants.SUBMIT_ANONYMOUS_FEEDBACK_QR.replace("{id}", reservationId),
                request.url.encodedPath
            )
            assertEquals(token, request.url.parameters["token"])
            respond(
                content = """{"message":"OK","data":{"redirectUrl":"https://example.com/thanks"}}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        val result: ApiResult<NetworkResponseModel<SubmitAnonymousFeedbackResponseDto>> =
            api.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        // Assert
        assertEquals(200, result.statusCode)
        assertEquals("https://example.com/thanks", result.body.data?.redirectUrl)
    }

    @Test
    fun `submitAnonymousFeedback returns ApiResult with null redirectUrl when field is null`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"OK","data":{"redirectUrl":null}}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        // Act
        val result: ApiResult<NetworkResponseModel<SubmitAnonymousFeedbackResponseDto>> =
            api.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        // Assert
        assertEquals(200, result.statusCode)
        assertNull(result.body.data?.redirectUrl)
    }

    @Test
    fun `submitAnonymousFeedback returns ApiResult with 401 when token is invalid`() = runTest {
        // Arrange
        val engine = MockEngine {
            respond(
                content = """{"message":"Unauthorized","data":null}""",
                status = HttpStatusCode.Unauthorized,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine, expectSuccess = false))

        // Act
        val result: ApiResult<NetworkResponseModel<SubmitAnonymousFeedbackResponseDto>> =
            api.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        // Assert
        assertEquals(401, result.statusCode)
        assertEquals("Unauthorized", result.body.message)
    }

    @Test(expected = java.io.IOException::class)
    fun `submitAnonymousFeedback throws IOException on network failure`() = runTest {
        // Arrange
        val engine = MockEngine { throw java.io.IOException("Network unreachable") }
        val api = FeedbackApi(buildClient(engine))

        // Act
        api.submitAnonymousFeedback(reservationId, token, feedbackRequest)
    }
}
