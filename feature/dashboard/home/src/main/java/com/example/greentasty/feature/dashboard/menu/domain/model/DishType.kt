package com.example.greentasty.feature.dashboard.menu.domain.model

import com.example.greentasty.core.common.constants.Strings

enum class DishType(val title:Int) {
    APPETIZER(Strings.menu_appetizer),
    MAIN_COURSE(Strings.menu_main_course),
    DESSERT(Strings.menu_dessert),

}