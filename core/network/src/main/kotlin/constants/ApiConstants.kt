package constants


object ApiConstants {

    const val HOST = "14hmujl0v1.execute-api.eu-west-1.amazonaws.com"
    const val BASE_PATH = "/api"

    const val LOGIN = "$BASE_PATH/auth/signin"
    const val REGISTER = "$BASE_PATH/auth/signup"
    const val POPULAR_DISHES = "$BASE_PATH/dishes/popular"

    const val LOCATIONS = "$BASE_PATH/locations"

}