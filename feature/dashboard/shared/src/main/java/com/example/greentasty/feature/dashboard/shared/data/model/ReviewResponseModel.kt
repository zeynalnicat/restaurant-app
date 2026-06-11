package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ReviewResponseModel(

    @SerialName("reviewId")
    val id:String? = null,
    @SerialName("reviewerName")
    val reviewerName:String? = null,
    @SerialName("description")
    val description:String? = null,
    @SerialName("reviewerImageUrl")
    val reviewerImageUrl:String? = null,
    @SerialName("rating")
    val rating:Double? = null,
    @SerialName("date")
    val date:String? = null


)
