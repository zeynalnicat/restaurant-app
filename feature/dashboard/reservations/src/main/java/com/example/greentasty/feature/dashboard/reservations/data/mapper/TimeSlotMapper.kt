package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.TimeSlotDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel

fun TimeSlotDto.toModel(): TimeSlotModel {
    return TimeSlotModel(
        id = this.id,
        from = this.from,
        to = this.to
    )
}
