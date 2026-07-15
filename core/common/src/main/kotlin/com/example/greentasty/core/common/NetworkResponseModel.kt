package com.example.greentasty.core.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Deprecated("Use NetworkResult instead")
@Serializable
data class NetworkResponseModel<T>(

    @SerialName("message")
    val message: String? = null,
    @SerialName("data")
    val data: T? = null,
)
