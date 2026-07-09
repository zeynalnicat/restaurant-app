package com.example.greentasty.core.network.constants


object ApiConstants {

    const val HOST = "api-handler-run25-team1-microservices-dev.development.krci-dev.cloudmentor.academy"
    const val BASE_PATH = "/api/v1"


    // Authentication
    const val LOGIN = "$BASE_PATH/auth/sign-in"
    const val REGISTER = "$BASE_PATH/auth/sign-up"
    const val SIGN_OUT = "$BASE_PATH/auth/sign-out"
    const val REFRESH_TOKEN = "$BASE_PATH/auth/refresh-token"


    const val POPULAR_DISHES = "$BASE_PATH/dishes/popular"

    const val LOCATIONS = "$BASE_PATH/locations"

    const val LOCATION_DETAIL = "$BASE_PATH/locations/{locationId}"

    const val SPECIALTY_DISHES = "$BASE_PATH/locations/{locationId}/speciality-dishes"

    const val LOCATION_FEEDBACKS = "$BASE_PATH/locations/{locationId}/feedbacks"

    const val LOCATION_SELECT_OPTIONS = "$BASE_PATH/locations/select-options"
    const val SEARCH_TABLES = "$BASE_PATH/bookings/tables"
    const val MAKE_RESERVATION = "$BASE_PATH/bookings/reservations"

    const val RESERVATIONS = "$BASE_PATH/bookings/my-reservations"

    const val CURRENT_PROFILE = "$BASE_PATH/users/profile"

    const val DISHES = "$BASE_PATH/dishes"
    const val DISH_DETAIL = "$BASE_PATH/dishes/{dishId}/details"
    const val DISH_VISITOR = "$BASE_PATH/dishes/visitor"

    const val USER_RESERVATIONS = "$BASE_PATH/bookings/my-reservations"
    const val RESERVATION_TIMESLOTS = "$BASE_PATH/timeslots/select-options"
    const val LOCATION_TABLES = "$BASE_PATH/locations/{locationId}/tables"
    const val WAITER_RESERVATIONS = "$BASE_PATH/bookings/waiter/reservations"



    const val CART = "$BASE_PATH/pre-orders/cart"

    const val CART_ITEM = "$BASE_PATH/pre-orders/cart/{reservationId}/items/{itemId}"

    const val SUBMIT_ORDER = "$BASE_PATH/pre-orders/{reservationId}/submit"

    const val CANCEL_ORDER = "$BASE_PATH/pre-orders/{reservationId}"

    const val PROFILE_UPDATE_DETAIL = "$BASE_PATH/users/profile"

    const val PROFILE_UPDATE_PASSWORD = "$BASE_PATH/users/profile/password"



    const val MENU_PRE_ORDER_DISH = "$BASE_PATH/pre-orders/cart/{reservationId}/items"

    const val CART_EDIT_SUBMITTED_ORDER = "$BASE_PATH/pre-orders/{reservationId}"

    const val RESERVATIONS_WAITER_DETAIL = "$BASE_PATH/bookings/reservations/{id}/waiter"

    const val RESERVATION_FEEDBACK = "$BASE_PATH/bookings/reservations/{id}/feedbacks"

    const val CUSTOMER_SEARCH = "$BASE_PATH/users/customers/search"

    const val GENERATE_ANONYMOUS_FEEDBACK_QR = "$BASE_PATH/bookings/reservations/{id}/feedback/anonymous/qr/generate"
    const val SUBMIT_ANONYMOUS_FEEDBACK_QR = "$BASE_PATH/bookings/reservations/{id}/feedback/anonymous/qr"

    const val RESERVATION_MODIFY = "$BASE_PATH/bookings/reservations/{id}"


}