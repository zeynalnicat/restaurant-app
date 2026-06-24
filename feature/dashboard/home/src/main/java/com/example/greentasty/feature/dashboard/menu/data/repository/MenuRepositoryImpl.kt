package com.example.greentasty.feature.dashboard.menu.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.core.common.pagination.mapper.toPageModel
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.menu.data.mapper.toDto
import com.example.greentasty.feature.dashboard.menu.domain.model.DishSortType
import com.example.greentasty.feature.dashboard.menu.domain.model.DishType
import com.example.greentasty.feature.dashboard.menu.domain.network.MenuApi
import com.example.greentasty.feature.dashboard.menu.domain.repository.MenuRepository
import com.example.greentasty.feature.dashboard.shared.data.mapper.toModel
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

            val response = menuApi.fetchMenuDishes(
                locationId = locationId,
                dishType = dishType.toDto(),
                dishSortType = sortType.toDto(),
                page = page,
                size = size
            )

            val data = response.data
                ?: throw AppException.HttpException(code = 500)

            data.toPageModel {
                it.toModel()
                    .copy(imageUrl = "https://media.istockphoto.com/id/501266025/photo/seekh-kabab-5.jpg?s=612x612&w=0&k=20&c=D6JXEtB4OLF9A91nAfDYLlh507LlbmP_M9PZBoJqD9Q=")
            }

        }
    }

    override suspend fun fetchMenuDishesForVisitor(
        page: Int,
        size: Int
    ): Result<Page<MenuDishModel>> {
        return safeResult {
            val response = menuApi.fetchMenuDishesForVisitor(page, size)
            val data = response.data ?: throw AppException.HttpException(code = 500)
            data.toPageModel { it.toModel() }
        }
    }

    override suspend fun fetchDishDetailById(id: String): Result<DishDetailsModel> {
        return safeResult {
            val response = menuApi.fetchDishDetail(id)
            val data = response.data ?: throw AppException.HttpException(code = 500)
            data.toModel()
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