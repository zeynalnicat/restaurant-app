package com.example.greentasty.feature.dashboard.location.data.mapper

import com.example.greentasty.feature.dashboard.location.data.model.SortType
import com.example.greentasty.feature.dashboard.location.domain.model.SortUiType


fun SortUiType.toResponseType() = SortType.valueOf(this.name)