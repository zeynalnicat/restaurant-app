package com.example.greentasty.feature.dashboard.book_table.data

import com.example.greentasty.core.common.util.DateTimeUtils
import com.example.greentasty.feature.dashboard.book_table.domain.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.TimeSlotModel

fun TableDto.toModel(): TableModel {
    return TableModel(
        tableId = tableId,
        tableNumber = tableNumber,
        capacity = capacity,
        locationAddress = locationAddress,
        imageUrl = imageUrl,
        date = DateTimeUtils.formatToDisplayDate(date),
        availableSlots = availableSlots.map { it.toModel() }
    )
}

fun TimeSlotDto.toModel(): TimeSlotModel {
    return TimeSlotModel(
        timeSlotId = timeSlotId,
        from = from,
        to = to
    )
}