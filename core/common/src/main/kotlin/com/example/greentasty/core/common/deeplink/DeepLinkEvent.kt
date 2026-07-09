package com.example.greentasty.core.common.deeplink

/**
 * Typed representation of a deep link event.
 * Add new event types here as your app grows.
 */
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
