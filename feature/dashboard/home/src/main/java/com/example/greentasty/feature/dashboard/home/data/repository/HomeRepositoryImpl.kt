package com.example.greentasty.feature.dashboard.home.data.repository

import android.util.Log
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.core.common.pagination.mapper.toPageModel
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.home.data.network.HomeApi
import com.example.greentasty.feature.dashboard.home.domain.repository.HomeRepository
import com.example.greentasty.feature.dashboard.shared.data.mapper.toModel
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import org.koin.core.annotation.Single


@Single
class HomeRepositoryImpl(
    private val homeApi: HomeApi
) : BaseRepository(), HomeRepository {

    override suspend fun fetchPopularDishes(
        page: Int,
        size: Int
    ): Result<Page<MenuDishModel>> {

        return safeResult {
            val response = homeApi.fetchPopularDishes(page, size)

            Log.e("response", "fetchPopularDishes: $response")

            val data = response.data
                ?: throw AppException.HttpException(code = 500)

            data.toPageModel {
                it.toModel()

            }
        }

    }


    override suspend fun fetchLocations(): Result<List<LocationModel>> {
        return safeResult {
            val response = homeApi.fetchLocations()
            Log.e("response", "fetchLocations: $response")
            val data = response.data
                ?: throw AppException.HttpException(code = 500)


            data.map {
                it.toModel().copy(
                    imageUrl = if (it.imageUrl.isNullOrEmpty()) "https://res.cloudinary.com/tourhq/image/upload/c_fill,f_auto,fl_progressive,g_auto,h_900,q_auto:best,w_1800/n9qxgfuhgvi2ty1tieca" else it.imageUrl
                        ?: ""
                )
            }
        }
    }
}
