package com.example.greentasty.core.common.pagination

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
class PaginationResponseModel<T> {

    @SerialName("content")
    val content: List<T>? = null

    @SerialName("totalElements")
    val totalElements: Long? = null

    @SerialName("totalPages")
    val totalPages: Int? = null

    @SerialName("last")
    val last: Boolean? = null

    @SerialName("first")
    val first: Boolean? = null

    @SerialName("page")
    val page: Int? = null

    @SerialName("size")
    val size: Int? = null


}

