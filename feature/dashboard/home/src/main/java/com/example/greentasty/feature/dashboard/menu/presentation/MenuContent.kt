package com.example.greentasty.feature.dashboard.menu.presentation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.example.greentasty.feature.dashboard.menu.presentation.components.MenuAppBar
import com.example.greentasty.feature.dashboard.shared.components.DishContainer
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.pagination.paginatedItems
import com.example.greentasty.uikit.components.pagination.rememberPaginationTrigger
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun MenuContent(
    state: MenuContract.State,
    postIntent: (MenuContract.Intent) -> Unit,
    navigateBack: () -> Unit,
) {

    val gridState = rememberLazyGridState()

    LaunchedEffect(Unit) {
        postIntent(MenuContract.Intent.FetchMenuDishes)
    }

    rememberPaginationTrigger(
        gridState = gridState,
        isLoadingMore = state.dishes.isLoading,
        isLast = state.dishes.isLast,
        onLoadMore = {
            postIntent(MenuContract.Intent.LoadNextPage)
        }
    )

    BaseScaffold(
        topBar = {
            MenuAppBar {
                navigateBack()
            }
        },
    ) {

        LazyVerticalGrid(
            state = gridState,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = BaseTheme.dimens.dp12),
            columns = GridCells.Fixed(2)
        ) {

            paginatedItems(
                contentItems = state.dishes.items,
                isLoadingMore = state.dishes.isLoading,
                key = { it.id },
                content = { dish, _ ->
                    DishContainer(
                        dish = dish
                    )
                }
            )
        }

    }
}