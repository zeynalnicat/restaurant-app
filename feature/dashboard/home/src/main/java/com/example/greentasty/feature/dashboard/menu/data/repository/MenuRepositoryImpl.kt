package com.example.greentasty.feature.dashboard.menu.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.core.common.pagination.mapper.toPageModel
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.menu.data.mapper.toDto
import com.example.greentasty.feature.dashboard.menu.domain.model.DishSortType
import com.example.greentasty.feature.dashboard.menu.domain.model.DishType
import com.example.greentasty.feature.dashboard.menu.domain.network.MenuApi
import com.example.greentasty.feature.dashboard.menu.domain.repository.MenuRepository
import com.example.greentasty.feature.dashboard.shared.data.mapper.toModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishDetailsResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import org.koin.core.annotation.Single


@Single
class MenuRepositoryImpl(
    private val menuApi: MenuApi,
) : BaseRepository(), MenuRepository {

    override suspend fun fetchMenuDishes(
        dishType: DishType,
        sortType: DishSortType,
        locationId: String,
        page: Int,
        size: Int
    ): Result<Page<MenuDishModel>> {
        return safeResult {

            when(val response = menuApi.fetchMenuDishes(
                locationId = locationId,
                dishType = dishType.toDto(),
                dishSortType = sortType.toDto(),
                page = page,
                size = size
            )){
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500)
                }

                is NetworkResult.Success<PaginationResponseModel<DishResponseModel>> -> {
                    response.data.toPageModel {
                        it.toModel()
                    }
                }
            }


        }
    }

    override suspend fun fetchMenuDishesForVisitor(
        page: Int,
        size: Int
    ): Result<Page<MenuDishModel>> {
        return safeResult {
            when(val response = menuApi.fetchMenuDishesForVisitor(page, size)){
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500)
                }
                is NetworkResult.Success<PaginationResponseModel<DishResponseModel>> -> {
                    response.data.toPageModel {
                        it.toModel()
                    }
                }
            }
        }
    }

    override suspend fun fetchDishDetailById(id: String): Result<DishDetailsModel> {
        return safeResult {
            when(val response = menuApi.fetchDishDetail(id)){
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500)
                }
                is NetworkResult.Success<DishDetailsResponseModel> -> {
                    response.data.toModel()
                }
            }

        }


    }

    override suspend fun preOrderDish(
        reservationId: String,
        dishId: String,
        quantity: Int
    ): Result<Unit> {
        return safeResult {
             menuApi.preOrderDish(reservationId, dishId, quantity)
        }
    }


}