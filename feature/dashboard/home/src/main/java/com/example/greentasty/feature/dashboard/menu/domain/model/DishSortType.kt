package com.example.greentasty.feature.dashboard.menu.domain.model

import com.example.greentasty.core.common.constants.Strings

enum class DishSortType(val title: Int) {

    POPULARITY_DESCENDING(Strings.menu_pop_desc),
    POPULARITY_ASCENDING(Strings.menu_pop_asc),
    PRICE_DESCENDING(Strings.menu_price_desc),
    PRICE_ASCENDING(Strings.menu_price_asc),
}