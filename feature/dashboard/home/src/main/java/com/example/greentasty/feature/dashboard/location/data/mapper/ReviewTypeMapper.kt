package com.example.greentasty.feature.dashboard.location.data.mapper

import com.example.greentasty.feature.dashboard.location.data.model.ReviewType
import com.example.greentasty.feature.dashboard.location.domain.model.ReviewUiType


fun ReviewUiType.toResponseType() = ReviewType.valueOf(this.name)