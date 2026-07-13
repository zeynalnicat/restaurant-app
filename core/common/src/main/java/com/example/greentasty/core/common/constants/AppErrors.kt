package com.example.greentasty.core.common.constants

import com.example.greentasty.core.common.UiText

object AppErrors {

    val emailRequired = UiText.StringResource(Strings.error_email_required)
    val passwordRequired = UiText.StringResource(Strings.error_password_required)
    val incorrectEmailOrPassword = UiText.StringResource(Strings.error_incorrect_email_or_password)
    val accountLocked = UiText.StringResource(Strings.error_account_locked)

    val EMPTY_TOKEN = UiText.StringResource(Strings.error_empty_token)
    val UNKNOWN_ERROR = UiText.StringResource(Strings.error_unknown)

    val FIRST_NAME_FIELD_ERROR = UiText.StringResource(Strings.error_first_name_field)
    val LAST_NAME_FIELD_ERROR = UiText.StringResource(Strings.error_last_name_field)

    val passwordNotMatch = UiText.StringResource(Strings.error_password_not_match)

    val noTablesAvailable = UiText.StringResource(Strings.error_no_tables_available)

    val INVALID_EMAIL = UiText.StringResource(Strings.error_invalid_email)

    val INVALID_PASSWORD = UiText.StringResource(Strings.error_invalid_password)

    val INVALID_WARNING = UiText.StringResource(Strings.error_invalid_warning)

    val HTTP_FORBIDDEN = UiText.StringResource(Strings.error_http_forbidden)
    val HTTP_NOT_FOUND = UiText.StringResource(Strings.error_http_not_found)
    val HTTP_CONFLICT = UiText.StringResource(Strings.error_http_conflict)
    val HTTP_VALIDATION = UiText.StringResource(Strings.error_http_validation)
    val HTTP_INTERNAL_SERVER = UiText.StringResource(Strings.error_http_internal_server)
    val HTTP_BAD_GATEWAY = UiText.StringResource(Strings.error_http_bad_gateway)
    val HTTP_SERVICE_UNAVAILABLE = UiText.StringResource(Strings.error_http_service_unavailable)
    val HTTP_ACCOUNT_EXISTS = UiText.StringResource(Strings.error_http_account_exists)

}
