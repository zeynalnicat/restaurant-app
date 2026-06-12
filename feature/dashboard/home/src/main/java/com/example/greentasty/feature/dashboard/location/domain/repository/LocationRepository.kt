package com.example.greentasty.feature.dashboard.location.domain.repository

import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.location.domain.model.LocationDetailModel
import com.example.greentasty.feature.dashboard.location.domain.model.ReviewUiType
import com.example.greentasty.feature.dashboard.location.domain.model.SortUiType
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.ReviewModel

interface LocationRepository {

    suspend fun getLocationDetail(locationId: String): Result<LocationDetailModel>

    suspend fun getSpecialtyDishes(
        locationId: String,
        page: Int,
        size: Int
    ): Result<Page<MenuDishModel>>

    suspend fun getReviews(
        locationId: String,
        type: ReviewUiType,
        page: Int,
        size: Int,
        sortBy: SortUiType
    ): Result<Page<ReviewModel>>

}
