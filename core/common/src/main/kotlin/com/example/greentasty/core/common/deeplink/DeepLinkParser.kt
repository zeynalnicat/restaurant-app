package com.example.greentasty.core.common.deeplink

import android.net.Uri

/**
 * Pure Kotlin parser — no Android UI dependencies.
 * Easy to unit test.
 *
 * Handles URLs like:
 * https://api.example.com/bookings/reservations/{reservationId}/feedback/anonymous/qr?token=xxx
 */
object DeepLinkParser {

    private const val PATH_BOOKINGS = "bookings"
    private const val PATH_RESERVATIONS = "reservations"
    private const val PATH_FEEDBACK = "feedback"
    private const val PATH_ANONYMOUS = "anonymous"
    private const val QUERY_TOKEN = "token"

    fun parse(uri: Uri): DeepLinkEvent {
        return runCatching {
            parseInternal(uri)
        }.getOrElse {
            DeepLinkEvent.Unknown(uri.toString())
        }
    }

    private fun parseInternal(uri: Uri): DeepLinkEvent {
        val segments = uri.pathSegments

        // Expected: /bookings/reservations/{id}/feedback/anonymous/qr
        val isAnonymousFeedback = segments.size >= 6 &&
                segments[0] == PATH_BOOKINGS &&
                segments[1] == PATH_RESERVATIONS &&
                segments[3] == PATH_FEEDBACK &&
                segments[4] == PATH_ANONYMOUS

        if (isAnonymousFeedback) {
            val reservationId = segments[2]
            val token = uri.getQueryParameter(QUERY_TOKEN)

            if (reservationId.isNotBlank() && !token.isNullOrBlank()) {
                return DeepLinkEvent.AnonymousFeedback(
                    reservationId = reservationId,
                    token = token
                )
            }
        }

        return DeepLinkEvent.Unknown(uri.toString())
    }
}
