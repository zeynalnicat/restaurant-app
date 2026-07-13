package com.example.greentasty.feature.dashboard.home.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.home.presentation.components.HomeHeader
import com.example.greentasty.feature.dashboard.menu.presentation.components.DishDetailsSheet
import com.example.greentasty.feature.dashboard.shared.components.DishContainer
import com.example.greentasty.feature.dashboard.shared.components.LocationContainer
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.uikit.components.base.BasePullToRefresh
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.pagination.paginatedItems
import com.example.greentasty.uikit.components.pagination.rememberPaginationTrigger
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
    state: HomeContract.State,
    postIntent: (HomeContract.Intent) -> Unit,
    navigateMenu: () -> Unit,
    navigateDetail: (String) -> Unit,
) {


    val gridState = rememberLazyGridState()

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    rememberPaginationTrigger(
        gridState = gridState,
        isLast = state.popularDishes.isLast,
        isLoadingMore = state.popularDishes.isLoading,
        onLoadMore = { postIntent(HomeContract.Intent.LoadNextPage) }
    )

    LaunchedEffect(Unit) {
        postIntent(HomeContract.Intent.FetchPopularDishes)
        postIntent(HomeContract.Intent.FetchLocations)
    }



    BasePullToRefresh(
        isRefreshing = state.popularDishes.isLoading && state.popularDishes.items.isEmpty(),
        onRefresh = { postIntent(HomeContract.Intent.Refresh) }
    ) {
        LazyVerticalGrid(
            state = gridState,
            columns = GridCells.Fixed(2),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                HomeHeader(
                    navigateMenu = navigateMenu
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {

                if (state.popularDishes.items.isNotEmpty() || state.popularDishes.isLoading) {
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

            if (state.popularDishes.items.isEmpty() && state.popularDishes.isLoading) {
                items(4, key = { "loading_popular_$it" }) { index ->
                    val isLeft = index % 2 == 0
                    val isRight = !isLeft
                    Box(
                        modifier = Modifier
                            .padding(
                                start = if (isLeft) BaseTheme.dimens.dp16 else BaseTheme.dimens.dp12 / 2,
                                end = if (isRight) BaseTheme.dimens.dp16 else BaseTheme.dimens.dp12 / 2,
                                top = if (index < 2) BaseTheme.dimens.dp0 else BaseTheme.dimens.dp12,
                            )
                            .clip(RoundedCornerShape(BaseTheme.dimens.dp16))
                    ) {
                        DishContainer(
                            dish = MenuDishModel.mock,
                            isLoading = true
                        )
                    }
                }
            }

            paginatedItems(
                contentItems = state.popularDishes.items,
                isLoadingMore = state.popularDishes.isLoading,
                key = { index, dish ->
                    if (dish.id.isEmpty()) "popular_dish_$index" else "dish_${dish.id}"
                },
                columns = 2,
            ) { item, _ ->
                DishContainer(
                    onClick = {
                        postIntent(HomeContract.Intent.SelectDish(it))
                    },
                    dish = item,
                )

            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                Spacer(modifier = Modifier.padding(top = BaseTheme.dimens.dp20))
            }

            item(span = { GridItemSpan(maxLineSpan) }) {

                if (state.locations.isNotEmpty() || state.isLocationLoading) {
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
                count = state.locations.size,
                key = { index -> "location_${state.locations[index].id}" }) {

                Box(
                    modifier = Modifier
                        .padding(
                            top = BaseTheme.dimens.dp12,
                        )
                        .padding(horizontal = BaseTheme.dimens.dp16)
                ) {
                    LocationContainer(
                        navigateDetail = navigateDetail,
                        location = state.locations[it],
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = BaseTheme.dimens.dp16),
                            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)

                        ) {
                            Image(
                                painter = painterResource(Drawables.icon_location),
                                contentDescription = ""
                            )

                            BaseText(
                                text = state.locations[it].address,
                                style = BaseTheme.style.s14Medium
                            )
                        }


                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = BaseTheme.dimens.dp16),
                        ) {
                            BaseText(
                                style = BaseTheme.style.s14Medium,
                                text = stringResource(Strings.home_total_capacity) + "   " + state.locations[it].totalCapacity.toString(),
                            )

                            BaseText(
                                style = BaseTheme.style.s14Medium,
                                text = stringResource(Strings.home_average_occupancy) + "   " + state.locations[it].averageOccupancy.toInt()
                                    .toString() + "%",
                            )

                        }
                    }
                }


            }
        }
    }


    AnimatedVisibility(
        visible = state.selectedDishId.isNotEmpty(),

        ) {
        DishDetailsSheet(
            dish = state.selectedDish,
            sheetState = sheetState,
            onDismiss = {
                postIntent(HomeContract.Intent.ClearDish)
            }
        )
    }
}

@DefaultPreview
@Composable
fun HomeContentPreview() {
    HomeContent(
        state = HomeContract.State(),
        postIntent = {},
        navigateMenu = {}
    ) { }
}
