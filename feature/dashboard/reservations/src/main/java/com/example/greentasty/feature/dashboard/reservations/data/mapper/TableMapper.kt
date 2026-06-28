package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.TableDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel

fun TableDto.toModel(): TableModel {
    return TableModel(
        id = this.id,
        tableNumber = this.tableNumber,
        capacity = this.capacity
    )
}