package com.example.greentasty.feature.dashboard.shared.data.network

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitFeedbackRequestDto
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FeedbackApiTest {

    private val json = Json { ignoreUnknownKeys = true; isLenient = true }
    private val jsonHeaders = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString())

    private fun buildClient(engine: MockEngine, expectSuccess: Boolean = false): HttpClient =
        HttpClient(engine) {
            install(ContentNegotiation) { json(json) }
            install(DefaultRequest) { contentType(ContentType.Application.Json) }
            this.expectSuccess = expectSuccess
        }

    private val reservationId = "res-001"
    private val token = "anon-token-xyz"

    private val feedbackRequest = SubmitFeedbackRequestDto(
        reservationId = reservationId,
        serviceRating = 4.5,
        serviceComment = "Great service",
        cuisineRating = 3.5,
        cuisineComment = "Good food"
    )

    // ── fetchFeedbackDetails ──────────────────────────────────────────────────

    @Test
    fun `fetchFeedbackDetails returns Success with waiter details on 200`() = runTest {
        val engine = MockEngine { request ->
            assertEquals(
                ApiConstants.RESERVATIONS_WAITER_DETAIL.replace("{id}", reservationId),
                request.url.encodedPath
            )
            respond(
                content = """{"waiterId":"w-1","firstName":"John","lastName":"Doe","imageUrl":"https://img.example.com/waiter.jpg","rating":4.8}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.fetchFeedbackDetails(reservationId)

        assertTrue(result is NetworkResult.Success)
        val data = (result as NetworkResult.Success).data
        assertEquals("w-1", data.waiterId)
        assertEquals("John", data.firstName)
        assertEquals(4.8, data.rating ?: 0.0, 0.0)
    }

    @Test
    fun `fetchFeedbackDetails returns Failure on 404`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"Reservation not found"}""",
                status = HttpStatusCode.NotFound,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.fetchFeedbackDetails(reservationId)

        assertTrue(result is NetworkResult.Failure)
        assertEquals(404, (result as NetworkResult.Failure).statusCode)
    }

    @Test
    fun `fetchFeedbackDetails returns Failure on 500`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"Internal Server Error"}""",
                status = HttpStatusCode.InternalServerError,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.fetchFeedbackDetails(reservationId)

        assertTrue(result is NetworkResult.Failure)
        assertEquals(500, (result as NetworkResult.Failure).statusCode)
    }

    @Test(expected = java.io.IOException::class)
    fun `fetchFeedbackDetails throws IOException on network failure`() = runTest {
        val engine = MockEngine { throw java.io.IOException("Network unreachable") }
        val api = FeedbackApi(buildClient(engine))

        api.fetchFeedbackDetails(reservationId)
    }

    // ── submitFeedback ────────────────────────────────────────────────────────

    @Test
    fun `submitFeedback returns Success on 200`() = runTest {
        val engine = MockEngine { request ->
            assertEquals(ApiConstants.RESERVATION_FEEDBACK, request.url.encodedPath)
            respond(
                content = """{"message":"Feedback submitted successfully"}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.submitFeedback(feedbackRequest)

        assertTrue(result is NetworkResult.Success)
    }

    @Test
    fun `submitFeedback returns Failure with suggestions on profanity 400`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"contains profanity","suggestions":["The waiter was not very attentive."],"errors":{}}""",
                status = HttpStatusCode.BadRequest,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.submitFeedback(feedbackRequest)

        assertTrue(result is NetworkResult.Failure)
        val failure = result as NetworkResult.Failure
        assertEquals("contains profanity", failure.message)
        assertEquals(400, failure.statusCode)
        assertEquals(listOf("The waiter was not very attentive."), failure.suggestions)
    }

    @Test
    fun `submitFeedback returns Failure without suggestions on regular 400`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"Invalid feedback data"}""",
                status = HttpStatusCode.BadRequest,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.submitFeedback(feedbackRequest)

        assertTrue(result is NetworkResult.Failure)
        val failure = result as NetworkResult.Failure
        assertEquals(400, failure.statusCode)
        assertNull(failure.suggestions)
    }

    @Test
    fun `submitFeedback returns Failure on 500`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"Internal Server Error"}""",
                status = HttpStatusCode.InternalServerError,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.submitFeedback(feedbackRequest)

        assertTrue(result is NetworkResult.Failure)
        assertEquals(500, (result as NetworkResult.Failure).statusCode)
    }

    // ── updateFeedback ────────────────────────────────────────────────────────

    @Test
    fun `updateFeedback returns Success on 200`() = runTest {
        val engine = MockEngine { request ->
            assertEquals(ApiConstants.RESERVATION_FEEDBACK, request.url.encodedPath)
            respond(
                content = """{"message":"Feedback updated successfully"}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.updateFeedback(feedbackRequest)

        assertTrue(result is NetworkResult.Success)
    }

    @Test
    fun `updateFeedback returns Failure with suggestions on profanity 400`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"contains profanity","suggestions":["The service was not satisfactory."],"errors":{}}""",
                status = HttpStatusCode.BadRequest,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.updateFeedback(feedbackRequest)

        assertTrue(result is NetworkResult.Failure)
        val failure = result as NetworkResult.Failure
        assertEquals("contains profanity", failure.message)
        assertEquals(listOf("The service was not satisfactory."), failure.suggestions)
    }

    @Test
    fun `updateFeedback returns Failure on 404`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"Reservation not found"}""",
                status = HttpStatusCode.NotFound,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.updateFeedback(feedbackRequest)

        assertTrue(result is NetworkResult.Failure)
        assertEquals(404, (result as NetworkResult.Failure).statusCode)
    }

    // ── getFeedback ───────────────────────────────────────────────────────────

    @Test
    fun `getFeedback returns Success with feedback details on 200`() = runTest {
        val engine = MockEngine { request ->
            assertEquals(ApiConstants.RESERVATION_FEEDBACK, request.url.encodedPath)
            respond(
                content = """{"feedbackId":"f-1","serviceRating":4.5,"serviceComment":"Good service","cuisineRating":3.0,"cuisineComment":"OK food","createdAt":"2024-01-01","waiterDetails":null}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.getFeedback(reservationId)

        assertTrue(result is NetworkResult.Success)
        val data = (result as NetworkResult.Success).data
        assertEquals("f-1", data.feedbackId)
        assertEquals(4.5, data.serviceRating ?: 0.0, 0.0)
        assertEquals("Good service", data.serviceComment)
    }

    @Test
    fun `getFeedback returns Failure on 500`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"Internal Server Error"}""",
                status = HttpStatusCode.InternalServerError,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.getFeedback(reservationId)

        assertTrue(result is NetworkResult.Failure)
        assertEquals(500, (result as NetworkResult.Failure).statusCode)
    }

    // ── submitAnonymousFeedback ───────────────────────────────────────────────

    @Test
    fun `submitAnonymousFeedback returns Success on 200`() = runTest {
        val engine = MockEngine { request ->
            assertEquals(
                ApiConstants.SUBMIT_ANONYMOUS_FEEDBACK_QR.replace("{id}", reservationId),
                request.url.encodedPath
            )
            assertEquals(token, request.url.parameters["token"])
            respond(
                content = """{"message":"Thank you for your feedback"}""",
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        assertTrue(result is NetworkResult.Success)
    }

    @Test
    fun `submitAnonymousFeedback returns Failure with suggestions on profanity 400`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"contains profanity","suggestions":["The waiter was not very attentive."],"errors":{}}""",
                status = HttpStatusCode.BadRequest,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        assertTrue(result is NetworkResult.Failure)
        val failure = result as NetworkResult.Failure
        assertEquals("contains profanity", failure.message)
        assertEquals(listOf("The waiter was not very attentive."), failure.suggestions)
    }

    @Test
    fun `submitAnonymousFeedback returns Failure on 401 unauthorized`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"message":"Unauthorized"}""",
                status = HttpStatusCode.Unauthorized,
                headers = jsonHeaders
            )
        }
        val api = FeedbackApi(buildClient(engine))

        val result = api.submitAnonymousFeedback(reservationId, token, feedbackRequest)

        assertTrue(result is NetworkResult.Failure)
        assertEquals(401, (result as NetworkResult.Failure).statusCode)
    }

    @Test(expected = java.io.IOException::class)
    fun `submitAnonymousFeedback throws IOException on network failure`() = runTest {
        val engine = MockEngine { throw java.io.IOException("Network unreachable") }
        val api = FeedbackApi(buildClient(engine))

        api.submitAnonymousFeedback(reservationId, token, feedbackRequest)
    }
}
