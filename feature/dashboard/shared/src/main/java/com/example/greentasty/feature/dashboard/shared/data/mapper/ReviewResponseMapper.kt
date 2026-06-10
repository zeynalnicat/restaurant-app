package com.example.greentasty.feature.dashboard.shared.data.mapper

import com.example.greentasty.feature.dashboard.shared.data.model.ReviewResponseModel
import com.example.greentasty.feature.dashboard.shared.domain.ReviewModel


fun ReviewResponseModel.toModel(): ReviewModel {

    return ReviewModel(
        id = id ?: "",
        reviewerName = reviewerName ?: "",
        description = description ?: "",
        reviewerImageUrl = reviewerImageUrl ?: "",
        rating = rating ?: 0.0,
        date = date ?: ""


    )
}