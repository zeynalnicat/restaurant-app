package com.example.greentasty.feature.dashboard.shared.interactor

import com.example.greentasty.feature.dashboard.shared.domain.MenuInteractorModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.koin.core.annotation.Single


@Single
class DishInteractor {

    private val _menu = MutableStateFlow<List<MenuInteractorModel>>(emptyList())

    val menu = _menu.asStateFlow()


    fun addMenu(dishId: String, count: Int) {
        _menu.update { m ->
            m.plus(MenuInteractorModel(dishId, count))
        }

    }


    fun existInMenu(dishId: String): Boolean {
        return _menu.value.any { it.dishId == dishId }
    }


    fun updateMenu(dishId: String, count: Int) {
        _menu.update { m ->
            m.map {
                if (it.dishId == dishId) {
                    it.copy(count = count)
                } else {
                    it
                }
            }
        }

    }

    fun reset() {
        _menu.value = emptyList()
    }
}