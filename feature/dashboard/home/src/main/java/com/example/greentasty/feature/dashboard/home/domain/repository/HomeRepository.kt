package com.example.greentasty.feature.dashboard.home.domain.repository

import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel

interface HomeRepository {

    suspend fun fetchPopularDishes(page:Int,size:Int): Result<Page<MenuDishModel>>
}