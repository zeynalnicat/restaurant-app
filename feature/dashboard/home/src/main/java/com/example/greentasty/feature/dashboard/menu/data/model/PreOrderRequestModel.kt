package com.example.greentasty.feature.dashboard.menu.data.model

import kotlinx.serialization.Serializable


@Serializable
data class PreOrderRequestModel(
    val dishId: String,
    val quantity: Int
)
