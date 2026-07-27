package com.example.greentasty.core.network.constants


object ApiConstants {

    const val HOST = "api-handler-run25-team1-microservices-dev.development.krci-dev.cloudmentor.academy"
    const val BASE_PATH = "/api/v1"


    // Authentication
    const val LOGIN = "$BASE_PATH/auth/sign-in"
    const val REGISTER = "$BASE_PATH/auth/sign-up"
    const val SIGN_OUT = "$BASE_PATH/auth/sign-out"
    const val REFRESH_TOKEN = "$BASE_PATH/auth/refresh-token"
    const val GOOGLE_LOGIN = "$BASE_PATH/auth/social/google"
    const val CONFIRM_SIGN_UP = "$BASE_PATH/auth/confirm-sign-up"
    const val RESEND_VERIFICATION_CODE = "$BASE_PATH/auth/sign-up/resend-verification-code"
    const val CAPTCHA = "$BASE_PATH/captcha"


    // Reset Password
    const val REQUEST_PASSWORD_RESET = "$BASE_PATH/auth/password-reset"
    const val VERIFY_CODE = "$BASE_PATH/auth/password-reset/verify"
    const val RESET_PASSWORD = "$BASE_PATH/auth/password-reset/confirm"


    // Locations
    const val LOCATIONS = "$BASE_PATH/locations"
    const val LOCATION_DETAIL = "$BASE_PATH/locations/{locationId}"
    const val LOCATION_FEEDBACKS = "$BASE_PATH/locations/{locationId}/feedbacks"
    const val LOCATION_SELECT_OPTIONS = "$BASE_PATH/locations/select-options"
    const val LOCATION_TABLES = "$BASE_PATH/locations/{locationId}/tables"
    const val SPECIALTY_DISHES = "$BASE_PATH/locations/{locationId}/speciality-dishes"


    // Dishes
    const val POPULAR_DISHES = "$BASE_PATH/dishes/popular"
    const val DISHES = "$BASE_PATH/dishes"
    const val DISH_DETAIL = "$BASE_PATH/dishes/{dishId}"
    const val DISH_VISITOR = "$BASE_PATH/dishes/visitor"
    const val SEARCH_DISH = "$BASE_PATH/dishes/search"



    // Profile
    const val CURRENT_PROFILE = "$BASE_PATH/users/profile"
    const val PROFILE_UPDATE_DETAIL = "$BASE_PATH/users/profile"

    const val PROFILE_UPDATE_PASSWORD = "$BASE_PATH/users/profile/password"

    const val REQUEST_EMAIL_CHANGE = "$BASE_PATH/users/profile/email"

    const val VERIFY_EMAIL_CHANGE = "$BASE_PATH/users/profile/email/verify"


    // Pre order
    const val CART_ITEM = "$BASE_PATH/pre-orders/cart/{reservationId}/items/{itemId}"

    const val MENU_PRE_ORDER_DISH = "$BASE_PATH/pre-orders/cart/{reservationId}/items"
    const val SUBMIT_ORDER = "$BASE_PATH/pre-orders/{reservationId}/submit"

    const val CART_EDIT_SUBMITTED_ORDER = "$BASE_PATH/pre-orders/{reservationId}"

    const val CANCEL_ORDER = "$BASE_PATH/pre-orders/{reservationId}"

    const val CART = "$BASE_PATH/pre-orders/cart"


    // Orders
    const val ORDERS = "$BASE_PATH/orders"



    // Bookings

    const val RESERVATIONS_WAITER_DETAIL = "$BASE_PATH/bookings/reservations/{id}/waiter"


    const val USER_RESERVATIONS = "$BASE_PATH/reservations"

    const val WAITER_RESERVATIONS = "$BASE_PATH/bookings/waiter/reservations"
    const val SEARCH_TABLES = "$BASE_PATH/bookings/tables"
    const val MAKE_RESERVATION = "$BASE_PATH/bookings/reservations"

    const val RESERVATION_MODIFY = "$BASE_PATH/bookings/reservations/{id}"

    const val RESERVATION_DELETE = "$BASE_PATH/reservations/{id}"

    const val RESERVATION_TIMESLOTS = "$BASE_PATH/reservations/timeslots/select-options"



    // Feedbacks
    const val RESERVATION_FEEDBACK = "$BASE_PATH/feedbacks"



    const val CUSTOMER_SEARCH = "$BASE_PATH/users/profile/customers/search"

    const val GENERATE_ANONYMOUS_FEEDBACK_QR = "$BASE_PATH/feedbacks/visitor/qr/generate"
    const val SUBMIT_ANONYMOUS_FEEDBACK_QR = "$BASE_PATH/feedbacks/visitor/qr"




}