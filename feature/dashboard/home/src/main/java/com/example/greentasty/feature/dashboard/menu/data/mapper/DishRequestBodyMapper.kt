package com.example.greentasty.feature.dashboard.menu.data.mapper

import com.example.greentasty.feature.dashboard.menu.data.model.DishSortTypeDto
import com.example.greentasty.feature.dashboard.menu.data.model.DishTypeDto
import com.example.greentasty.feature.dashboard.menu.domain.model.DishSortType
import com.example.greentasty.feature.dashboard.menu.domain.model.DishType


fun DishSortType.toDto() = DishSortTypeDto.valueOf(this.name)

fun DishType.toDto() = DishTypeDto.valueOf(this.name)