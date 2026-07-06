package com.example.greentasty.feature.dashboard.location.domain.model

import com.example.greentasty.core.common.constants.Strings

enum class SortUiType(val title:Int) {
    OLDEST_FIRST(Strings.location_sort_oldest_first),
    NEWEST_FIRST(Strings.location_sort_newest_first),
    TOP_RATED_FIRST(Strings.location_sort_top_rated_first),
    LOW_RATED_FIRST(Strings.location_sort_low_rated_first)
}