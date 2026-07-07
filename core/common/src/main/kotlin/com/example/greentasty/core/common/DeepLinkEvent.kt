package com.example.greentasty.core.common

sealed interface DeepLinkEvent {

    /**
     * Fired when a customer scans an anonymous feedback QR code.
     *
     * @param reservationId The reservation this feedback is for
     * @param token Anonymous token authorizing feedback submission
     */
    data class AnonymousFeedback(
        val reservationId: String,
        val token: String
    ) : DeepLinkEvent

    /**
     * Fired when a deep link is received but cannot be parsed.
     * Useful for logging or showing a fallback UI.
     */
    data class Unknown(val uri: String) : DeepLinkEvent
}