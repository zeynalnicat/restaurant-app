package com.example.greentasty.feature.dashboard.home.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.home.presentation.components.HomeHeader
import com.example.greentasty.feature.dashboard.shared.components.DishContainer
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun HomeContent(
    state: HomeContract.State,
    postIntent: (HomeContract.Intent) -> Unit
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
        if (shouldLoadMore.value && !state.isLoadingMore && !state.isLast) {
            postIntent(HomeContract.Intent.LoadNextPage)
        }
    }

    LaunchedEffect(Unit) {
        postIntent(HomeContract.Intent.FetchPopularDishes)
    }

    LazyVerticalGrid(
        modifier = Modifier.fillMaxSize(),
        state = gridState,
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(bottom = BaseTheme.dimens.dp16)
    ) {

        item(span = { GridItemSpan(2) }) {
            HomeHeader(
                navigateMenu = {}
            )
        }

        item(span = { GridItemSpan(2) }) {
            Text(
                text = stringResource(Strings.home_popular_dishes),
                style = BaseTheme.style.s20Medium,
                modifier = Modifier.padding(
                    horizontal = BaseTheme.dimens.dp16,
                    vertical = BaseTheme.dimens.dp16
                )
            )
        }

        items(state.popularDishes.size) { index ->
            Box(
                modifier = Modifier.padding(
                    start = if (index % 2 == 0) BaseTheme.dimens.dp16 else BaseTheme.dimens.dp8,
                    end = if (index % 2 == 0) BaseTheme.dimens.dp8 else BaseTheme.dimens.dp16,
                    bottom = BaseTheme.dimens.dp16
                )
            ) {
                DishContainer(dish = state.popularDishes[index])
            }
        }

        if (state.isLoadingMore) {
            item(span = { GridItemSpan(2) }) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(BaseTheme.dimens.dp16)
                    )
                }
            }
        }
    }
}
