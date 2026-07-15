package com.example.greentasty.feature.dashboard.location.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.core.common.pagination.mapper.toPageModel
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.location.data.mapper.toModel
import com.example.greentasty.feature.dashboard.location.data.mapper.toResponseType
import com.example.greentasty.feature.dashboard.location.data.model.LocationDetailResponseModel
import com.example.greentasty.feature.dashboard.location.data.network.LocationApi
import com.example.greentasty.feature.dashboard.location.domain.model.LocationDetailModel
import com.example.greentasty.feature.dashboard.location.domain.model.ReviewUiType
import com.example.greentasty.feature.dashboard.location.domain.model.SortUiType
import com.example.greentasty.feature.dashboard.location.domain.repository.LocationRepository
import com.example.greentasty.feature.dashboard.shared.data.mapper.toModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.ReviewModel
import org.koin.core.annotation.Single


@Single
class LocationRepositoryImpl(
    private val locationApi: LocationApi
) : BaseRepository(), LocationRepository {
    override suspend fun getLocationDetail(locationId: String): Result<LocationDetailModel> {
        return safeResult {
            when (val response = locationApi.getLocationDetail(locationId)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500)
                }

                is NetworkResult.Success<LocationDetailResponseModel> -> {
                    response.data.toModel()
                }
            }

        }
    }

    override suspend fun getSpecialtyDishes(
        locationId: String,
    ): Result<Page<MenuDishModel>> {
        return safeResult {
            when (val response = locationApi.getSpecialtyDishes(locationId)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500)
                }

                is NetworkResult.Success<List<DishResponseModel>> -> {
                    val data = response.data

                    Page(
                        items = data.map { it.toModel() },
                        totalPages = 1,
                        page = 1,
                        isLast = true
                    )
                }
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
            when(val response = locationApi.getReviews(
                locationId,
                type.toResponseType(),
                page,
                size,
                sortBy.toResponseType()
            )){
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500)
                }
                is NetworkResult.Success -> {
                    response.data.toPageModel {
                        it.toModel()
                    }
                }
            }

        }
    }

}