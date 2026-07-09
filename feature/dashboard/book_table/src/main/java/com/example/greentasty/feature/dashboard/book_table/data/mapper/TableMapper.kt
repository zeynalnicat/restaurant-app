package com.example.greentasty.feature.dashboard.book_table.data.mapper

import com.example.greentasty.core.common.util.DateTimeUtils
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.TableDto
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.TimeSlotDto
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel

fun TableDto.toModel(): TableModel {
    return TableModel(
        tableId = tableId.orEmpty(),
        tableNumber = tableNumber ?: 0,
        capacity = capacity?: 0,
        locationAddress = locationAddress.orEmpty(),
        imageUrl = imageUrl.orEmpty(),
        date = DateTimeUtils.formatToDisplayDate(date?:""),
        availableSlots = availableSlots?.map { it.toModel() } ?: emptyList()
    )
}

fun TimeSlotDto.toModel(): TimeSlotModel {
    return TimeSlotModel(
        timeSlotId = timeSlotId,
        from = from,
        to = to
    )
}