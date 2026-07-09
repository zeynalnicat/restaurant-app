package com.example.greentasty.feature.dashboard.menu.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.menu.domain.model.DishSortType
import com.example.greentasty.feature.dashboard.menu.domain.model.DishType
import com.example.greentasty.feature.dashboard.menu.presentation.components.DishDetailsSheet
import com.example.greentasty.feature.dashboard.menu.presentation.components.MenuAppBar
import com.example.greentasty.feature.dashboard.shared.components.DishContainer
import com.example.greentasty.feature.dashboard.shared.domain.DishState
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.FilterTag
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.pagination.paginatedItems
import com.example.greentasty.uikit.components.pagination.rememberPaginationTrigger
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuContent(
    state: MenuContract.State,
    postIntent: (MenuContract.Intent) -> Unit,
    locationId: String,
    navigateBack: () -> Unit,
) {

    val gridState = rememberLazyGridState()
    val isGuestMode = LocalAccountInfo.current.role == AuthenticationRole.GUEST

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(Unit) {
        postIntent(MenuContract.Intent.FetchMenuDishes(isGuestMode, locationId))
    }

    LaunchedEffect(isGuestMode, state.filterType, state.sortType) {
        postIntent(MenuContract.Intent.ResetMenu)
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

            if (!isGuestMode) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = BaseTheme.dimens.dp16),
                    ) {

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
                        ) {
                            DishType.entries.forEach {
                                FilterTag(
                                    tag = stringResource(it.title),
                                    shape = RoundedCornerShape(BaseTheme.dimens.dp8),
                                    unselectedStyle = ButtonStyle.Secondary,
                                    isSelected = it == state.filterType,
                                    onSelected = { postIntent(MenuContract.Intent.FilerByType(it)) }
                                )
                            }
                        }

                        Spacer(BaseTheme.dimens.dp16)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12)
                        ) {
                            BaseText(
                                text = stringResource(Strings.location_sort_by),
                                style = BaseTheme.style.s14Medium
                            )

                            BaseDropdown(
                                borderColor = BaseTheme.palette.green200,
                                itemColor = BaseTheme.palette.green200,
                                items = DishSortType.entries,
                                selectedItem = state.sortType,
                                itemLabel = { stringResource(it.title) },
                                onItemSelected = {
                                    postIntent(MenuContract.Intent.SortBy(it))

                                }
                            )
                        }

                        Spacer(BaseTheme.dimens.dp16)
                    }

                }
            }

            if (
                state.dishes.items.isEmpty() &&
                state.dishes.isLoading
            ) {
                items(count = 6, key = { "loading_menu_$it" }) { index ->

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
                contentItems = state.dishes.items,
                isLoadingMore = state.dishes.isLoading,
                key = { index, dish ->
                    if (dish.id.isEmpty()) "menu_dish_$index" else "dish_${dish.id}"
                },
                content = { dish, _ ->
                    DishContainer(
                        dish = dish,
                        onClick = {
                            postIntent(MenuContract.Intent.SelectDish(it))
                        },
                        preOrder = if (locationId.isNotEmpty() && dish.state == DishState.ACTIVE) {
                            {
                                postIntent(MenuContract.Intent.PreOrder(dish.id))
                            }
                        } else {
                            null
                        }
                    )
                }
            )

        }


        AnimatedVisibility(
            visible = state.selectedDishId.isNotEmpty(),

            ) {
            DishDetailsSheet(
                dish = state.selectedDish,
                sheetState = sheetState,
                onDismiss = {
                    postIntent(MenuContract.Intent.ClearDish)
                },
                preOrder = if (locationId.isNotEmpty() && state.selectedDish.state == DishState.ACTIVE.name) {
                    {
                        postIntent(MenuContract.Intent.PreOrder(state.selectedDish.id))
                    }
                } else {
                    null
                }
            )
        }

    }
}