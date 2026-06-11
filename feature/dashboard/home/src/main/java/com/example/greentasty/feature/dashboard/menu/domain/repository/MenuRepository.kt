package com.example.greentasty.feature.dashboard.menu.domain.repository

import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel

interface MenuRepository {

    suspend fun fetchMenuDishes(page: Int, size: Int): Result<Page<MenuDishModel>>
}