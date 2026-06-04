
// To be implemented further with Ktor



data class NetworkResponseModel<T>(
    val message: String? = null,
    val success: Boolean? = null,
    val data: T? = null,

)
