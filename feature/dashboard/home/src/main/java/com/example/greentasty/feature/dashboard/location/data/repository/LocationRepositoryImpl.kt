package com.example.greentasty.feature.dashboard.location.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.core.common.pagination.mapper.toPageModel
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.location.data.mapper.toModel
import com.example.greentasty.feature.dashboard.location.data.mapper.toResponseType
import com.example.greentasty.feature.dashboard.location.data.network.LocationApi
import com.example.greentasty.feature.dashboard.location.domain.model.LocationDetailModel
import com.example.greentasty.feature.dashboard.location.domain.model.ReviewUiType
import com.example.greentasty.feature.dashboard.location.domain.model.SortUiType
import com.example.greentasty.feature.dashboard.location.domain.repository.LocationRepository
import com.example.greentasty.feature.dashboard.shared.data.mapper.toModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.ReviewModel
import org.koin.core.annotation.Single


@Single
class LocationRepositoryImpl(
    private val locationApi: LocationApi
) : BaseRepository(), LocationRepository {
    override suspend fun getLocationDetail(locationId: String): Result<LocationDetailModel> {
        return safeResult {
            val response = locationApi.getLocationDetail(locationId)
            val data = response.data ?: throw AppException.HttpException(code = 500)

            data.toModel().copy(
                imageUrl = if (data.imageUrl.isNullOrEmpty()) "https://res.cloudinary.com/tourhq/image/upload/c_fill,f_auto,fl_progressive,g_auto,h_900,q_auto:best,w_1800/n9qxgfuhgvi2ty1tieca" else data.imageUrl
            )
        }
    }

    override suspend fun getSpecialtyDishes(
        locationId: String,
        page: Int,
        size: Int
    ): Result<Page<MenuDishModel>> {
        return safeResult {
            val response = locationApi.getSpecialtyDishes(locationId, page, size)
            val data = response.data ?: throw AppException.HttpException(code = 500)

            data.toPageModel {
                it.toModel()
            }
        }
    }

    override suspend fun getReviews(
        locationId: String,
        type: ReviewUiType,
        page: Int,
        size: Int,
        sortBy: SortUiType
    ): Result<Page<ReviewModel>> {
        return safeResult {
            val response = locationApi.getReviews(locationId, type.toResponseType(), page, size, sortBy.toResponseType())
            val data = response.data ?: throw AppException.HttpException(code = 500)

            data.toPageModel {
                it.toModel()
            }
        }
    }

}