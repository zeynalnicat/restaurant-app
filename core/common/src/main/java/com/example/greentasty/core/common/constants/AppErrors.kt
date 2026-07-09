package com.example.greentasty.core.common.constants

object AppErrors {

    const val emailRequired = "Email address is required. Please enter your email to continue"
    const val passwordRequired = "Password is required. Please enter your password to continue"
    const val incorrectEmailOrPassword =
        "Incorrect email or password. Try again or create an account."
    const val accountLocked =
        "Your account is temporarily locked due to multiple failed login attempts. Please try again later."


    const val EMPTY_TOKEN = "Missing tokens"

    const val UNKNOWN_ERROR = "Unknown error"

    const val FIRST_NAME_FIELD_ERROR =
        "First name must be up to 50 characters. Only Latin letters, hyphens, and apostrophes are allowed."

    const val LAST_NAME_FIELD_ERROR =
        "Last name must be up to 50 characters. Only Latin letters, hyphens, and apostrophes are allowed."

    const val passwordNotMatch = "Passwords do not match"

    const val noTablesAvailable = "No available reservations found.\n" +
            "\n" +
            "Please adjust your location, date, time, or guest count and try again"

    const val INVALID_EMAIL =
        "Invalid email address. Please ensure it follows the format: username@domain.com"

    const val INVALID_PASSWORD =
        "Password must be at least 8 characters long and contain at least one uppercase letter, one lowercase letter, one digit, and one special character."

    const val INVALID_WARNING =
        "Invalid credentials. You have 1 attempt remaining before your account is temporarily locked."

}