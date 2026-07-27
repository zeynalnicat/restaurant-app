package com.example.greentasty.core.common

import com.example.greentasty.core.common.constants.AppErrors

sealed class AppException(
    val uiText: UiText? = null,
    override val message: String,
    override val cause: Throwable? = null
) : Exception(message, cause) {

    data class HttpException(
        val code: Int,
        val errorBody: String? = null,
        val customUiText: UiText? = null,
        val identifier: String? = null,
        val codeText: String? = null,
        val suggestions: List<String>? = null,
        override val cause: Throwable? = null
    ) : AppException(
        uiText = customUiText ?: errorBody?.let { UiText.DynamicString(it) } ?: getUiMessage(code),
        message = errorBody ?: "HTTP error $code",
        cause = cause
    ) {
        val isClientError: Boolean get() = code in 400..499
        val isServerError: Boolean get() = code in 500..599

        val isUnauthorized: Boolean get() = code == 401

        val isInvalidEmail: Boolean get() = code == 400
        val isForbidden: Boolean get() = code == 403
        val isNotFound: Boolean get() = code == 404
        val isConflict: Boolean get() = code == 409
        val isAccountAlreadyExists: Boolean get() = code == 409 || code == 429
        val isAccountLocked: Boolean get() = code == 423

        val isInternalServer: Boolean get() = code == 500
        val isServiceUnavailable: Boolean get() = code == 503

        companion object {
            private fun getUiMessage(code: Int): UiText = when (code) {
                400 -> AppErrors.INVALID_EMAIL
                401 -> AppErrors.incorrectEmailOrPassword
                403 -> AppErrors.HTTP_FORBIDDEN
                404 -> AppErrors.HTTP_NOT_FOUND
                409 -> AppErrors.HTTP_CONFLICT
                422 -> AppErrors.HTTP_VALIDATION
                423 -> AppErrors.accountLocked
                429 -> AppErrors.HTTP_ACCOUNT_EXISTS
                500 -> AppErrors.HTTP_INTERNAL_SERVER
                502 -> AppErrors.HTTP_BAD_GATEWAY
                503 -> AppErrors.HTTP_SERVICE_UNAVAILABLE
                else -> AppErrors.UNKNOWN_ERROR
            }
        }
    }

    data class NoInternetException(
        override val cause: Throwable? = null
    ) : AppException(
        uiText = UiText.DynamicString("No internet connection"),
        message = "No internet connection",
        cause = cause
    )

    data class TimeoutException(
        val timeoutType: TimeoutType = TimeoutType.UNKNOWN,
        override val cause: Throwable? = null
    ) : AppException(
        uiText = UiText.DynamicString("Connection timed out (${timeoutType.name.lowercase()})"),
        message = "Connection timed out (${timeoutType.name.lowercase()})",
        cause = cause
    ) {
        enum class TimeoutType {
            CONNECT,    // Could not establish connection
            REQUEST,    // Request took too long
            SOCKET,     // Socket read/write timeout
            UNKNOWN
        }
    }

    data class SerializationException(
        override val cause: Throwable? = null
    ) : AppException(
        uiText = UiText.DynamicString("Failed to parse response: ${cause?.message}"),
        message = "Failed to parse response: ${cause?.message}",
        cause = cause
    )

    data class UnknownException(
        val customUiText: UiText? = null,
        override val cause: Throwable? = null
    ) : AppException(
        uiText = customUiText ?: cause?.message?.let { UiText.DynamicString(it) } ?: AppErrors.UNKNOWN_ERROR,
        message = cause?.message ?: "Unknown network error",
        cause = cause
    )
}
