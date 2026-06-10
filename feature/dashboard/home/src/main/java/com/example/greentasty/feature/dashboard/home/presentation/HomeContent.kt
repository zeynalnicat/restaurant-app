package com.example.greentasty.feature.dashboard.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.home.presentation.components.HomeHeader
import com.example.greentasty.feature.dashboard.shared.components.DishContainer
import com.example.greentasty.feature.dashboard.shared.components.LocationContainer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.pagination.paginatedItems
import com.example.greentasty.uikit.components.pagination.rememberPaginationTrigger
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun HomeContent(
    state: HomeContract.State,
    postIntent: (HomeContract.Intent) -> Unit,
    navigateMenu: () -> Unit,
) {


    val gridState = rememberLazyGridState()

    rememberPaginationTrigger(
        gridState = gridState,
        isLast = state.isLast,
        isLoadingMore = state.isLoadingMore,
        onLoadMore = { postIntent(HomeContract.Intent.FetchPopularDishes) }
    )

    LaunchedEffect(Unit) {
        postIntent(HomeContract.Intent.FetchPopularDishes)
        postIntent(HomeContract.Intent.FetchLocations)
    }



    LazyVerticalGrid(
        modifier = Modifier.padding(bottom = BaseTheme.dimens.dp16),
        state = gridState,
        columns = GridCells.Fixed(2),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            HomeHeader(
                navigateMenu = navigateMenu
            )
        }

        item(span = { GridItemSpan(maxLineSpan) }) {

            state.popularDishes.ifEmpty { null }?.let {
                BaseText(
                    text = stringResource(Strings.home_popular_dishes),
                    style = BaseTheme.style.s20Medium,
                    modifier = Modifier.padding(
                        horizontal = BaseTheme.dimens.dp16,
                        vertical = BaseTheme.dimens.dp16
                    )
                )
            }

        }

        paginatedItems(
            contentItems = state.popularDishes,
            isLoadingMore = state.isLoadingMore,
            key = { it.id },
            columns = 2
        ) { item, _ ->
            DishContainer(
                dish = item,
            )

        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            Spacer(modifier = Modifier.padding(top = BaseTheme.dimens.dp20))
        }

        item(span = { GridItemSpan(maxLineSpan) }) {

            if (state.locations.isNotEmpty()) {
                BaseText(
                    text = stringResource(Strings.home_locations),
                    style = BaseTheme.style.s20Medium,
                    modifier = Modifier.padding(
                        horizontal = BaseTheme.dimens.dp16,
                    )
                )
            }

        }

        items(
            span = { GridItemSpan(maxLineSpan) },
            count = state.locations.size, key = { index -> state.locations[index].id }) {

            Box(
                modifier = Modifier
                    .padding(
                        top = BaseTheme.dimens.dp12,
                    )
                    .padding(horizontal = BaseTheme.dimens.dp16)
            ) {
                LocationContainer(
                    location = state.locations[it],
                )
            }


        }


    }

}
