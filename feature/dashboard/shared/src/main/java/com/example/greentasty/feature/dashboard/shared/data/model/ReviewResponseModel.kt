package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ReviewResponseModel(

    @SerialName("reviewId")
    val id:String? = null,
    @SerialName("userName")
    val reviewerName:String? = null,
    @SerialName("comment")
    val description:String? = null,
    @SerialName("userAvatarUrl")
    val reviewerImageUrl:String? = null,
    @SerialName("rate")
    val rating:Double? = null,
    @SerialName("date")
    val date:String? = null


)
