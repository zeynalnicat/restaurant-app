package com.example.greentasty.feature.dashboard.menu.domain.repository

import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.menu.domain.model.DishSortType
import com.example.greentasty.feature.dashboard.menu.domain.model.DishType
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel

interface MenuRepository {

    suspend fun fetchMenuDishes(dishType: DishType,sortType: DishSortType,locationId:String,page: Int, size: Int): Result<Page<MenuDishModel>>

    suspend fun fetchMenuDishesForVisitor(page: Int, size: Int): Result<Page<MenuDishModel>>

    suspend fun fetchDishDetailById(id:String): Result<DishDetailsModel>

    suspend fun preOrderDish(reservationId: String, dishId: String, quantity: Int): Result<Unit>
}