package com.example.greentasty.feature.dashboard.reservations.domain.model

data class FeedbackModel(
    val feedbackId: String,
    val type: FeedbackType,
    val comment: String,
    val rating: Double,
    val createdAt: String,
    val waiterDetails: WaiterDetailsModel,
) {

    companion object {
        val EMPTY = FeedbackModel(
            feedbackId = "",
            type = FeedbackType.SERVICE_QUALITY,
            comment = "",
            rating = 0.0,
            createdAt = "",
            waiterDetails = WaiterDetailsModel.EMPTY
        )
    }

}


enum class FeedbackType(val title: String) {
    SERVICE_QUALITY("Service Quality"),
    CUISINE_EXPERIENCE("Cuisine Experience")
}