package com.example.greentasty.core.common

sealed class AppException(
    override val message: String,
    override val cause: Throwable? = null
) : Exception(message, cause) {

    data class HttpException(
        val code: Int,
        val errorBody: String? = null,
        val identifier: String? = null,
        override val cause: Throwable? = null
    ) : AppException(
        message = errorBody ?: getDefaultMessage(code),
        cause = cause
    ) {
        val isClientError: Boolean get() = code in 400..499
        val isServerError: Boolean get() = code in 500..599

        val isUnauthorized: Boolean get() = code == 401

        val isInvalidEmail: Boolean get() = code == 400
        val isForbidden: Boolean get() = code == 403
        val isNotFound: Boolean get() = code == 404
        val isConflict: Boolean get() = code == 409
        val isAccountAlreadyExists: Boolean get() = code == 429
        val isAccountLocked: Boolean get() = code == 423

        val isInternalServer: Boolean get() = code == 500
        val isServiceUnavailable: Boolean get() = code == 503

        companion object {
            private fun getDefaultMessage(code: Int): String = when (code) {
                400 -> "Invalid email address. Please ensure it follows the format: username@domain.com"
                401 -> "Incorrect email or password. Try again or create an account."
                403 -> "Forbidden"
                404 -> "Not found"
                409 -> "Conflict"
                422 -> "Validation error"
                423 -> "Your account is temporarily locked..."
                429 -> "Account already exists"
                500 -> "Internal server error"
                502 -> "Bad gateway"
                503 -> "Service unavailable"
                else -> "Unknown error"
            }
        }
    }

    data class NoInternetException(
        override val cause: Throwable? = null
    ) : AppException(
        message = "No internet connection",
        cause = cause
    )

    data class TimeoutException(
        val timeoutType: TimeoutType = TimeoutType.UNKNOWN,
        override val cause: Throwable? = null
    ) : AppException(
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
        message = "Failed to parse response: ${cause?.message}",
        cause = cause
    )

    data class UnknownException(
        override val cause: Throwable? = null
    ) : AppException(
        message = cause?.message ?: "Unknown network error",
        cause = cause
    )
}