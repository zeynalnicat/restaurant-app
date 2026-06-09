package com.example.greentasty.feature.dashboard.home.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.shared.components.DishContainer
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun HomePopularDishes(
    dishes: List<MenuDishModel>,
    isLoadingMore: Boolean,
    isLast: Boolean,
    onLoadMore: () -> Unit
) {
    val gridState = rememberLazyGridState()

    val shouldLoadMore = remember {
        derivedStateOf {
            val lastVisibleItem = gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
            val totalItems = gridState.layoutInfo.totalItemsCount

            lastVisibleItem != null &&
                    lastVisibleItem >= totalItems - 4
        }
    }

    LaunchedEffect(shouldLoadMore.value) {
        if (shouldLoadMore.value && !isLoadingMore && !isLast) {
            onLoadMore()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = BaseTheme.dimens.dp16)
    ) {
        Text(
            text = stringResource(Strings.home_popular_dishes),
            style = BaseTheme.style.s20Medium
        )

        LazyVerticalGrid(
            state = gridState,
            contentPadding = PaddingValues(BaseTheme.dimens.dp12),
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxWidth()
        ) {

            items(dishes.size) { index ->
                DishContainer(dish = dishes[index])
            }

            if (isLoadingMore) {
                item(span = { GridItemSpan(2) }) {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(BaseTheme.dimens.dp16)
                    )
                }
            }
        }
    }
}