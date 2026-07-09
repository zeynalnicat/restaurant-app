package com.example.greentasty.core.common

import android.net.Uri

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

        // Expected: /api/v1/bookings/reservations/{id}/feedback/anonymous/qr
        val isAnonymousFeedback = segments.size >= 8 &&
                segments[0] == "api" &&
                segments[1] == "v1" &&
                segments[2] == PATH_BOOKINGS &&
                segments[3] == PATH_RESERVATIONS &&
                segments[5] == PATH_FEEDBACK &&
                segments[6] == PATH_ANONYMOUS

        if (isAnonymousFeedback) {
            val reservationId = segments[4]
            val token = uri.getQueryParameter(QUERY_TOKEN)

            if (reservationId.isNotBlank() && !token.isNullOrBlank()) {
                return DeepLinkEvent.AnonymousFeedback(
                    reservationId = reservationId,
                    token = token,
                )
            }
        }

        return DeepLinkEvent.Unknown(uri.toString())
    }
}