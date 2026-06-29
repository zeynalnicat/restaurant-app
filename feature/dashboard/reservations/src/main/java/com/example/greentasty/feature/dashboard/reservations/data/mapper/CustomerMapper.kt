package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.CustomerDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel

fun CustomerDto.toModel(): CustomerModel = CustomerModel(
    id = id.orEmpty(),
    firstName = firstName.orEmpty(),
    lastName = lastName.orEmpty(),
    email = email.orEmpty(),
)
