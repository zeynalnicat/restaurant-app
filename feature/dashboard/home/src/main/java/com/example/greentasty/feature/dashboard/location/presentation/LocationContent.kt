package com.example.greentasty.feature.dashboard.location.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import coil3.compose.AsyncImage
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.location.domain.model.ReviewUiType
import com.example.greentasty.feature.dashboard.location.domain.model.SortUiType
import com.example.greentasty.feature.dashboard.location.presentation.components.ReviewContainer
import com.example.greentasty.feature.dashboard.menu.presentation.components.DishDetailsSheet
import com.example.greentasty.feature.dashboard.shared.components.DishContainer
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.ReviewModel
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.FilterTag
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.components.RatingText
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.pagination.paginatedItems
import com.example.greentasty.uikit.components.pagination.rememberPaginationTrigger
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationContent(
    state: LocationContract.State,
    postIntent: (LocationContract.Intent) -> Unit,
    navigateBack: () -> Unit,
    navigateBookTable: () -> Unit,
) {

    val accountInfo = LocalAccountInfo.current
    val gridState = rememberLazyGridState()

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    rememberPaginationTrigger(
        gridState = gridState,
        onLoadMore = {
            postIntent(LocationContract.Intent.LoadNextPageReviews)
        },
        isLast = state.reviews.isLast,
        isLoadingMore = state.reviews.isLoading,
        loadMoreThreshold = 1

    )




    BaseScaffold(
        topBar = {
            BaseAppBar(
                title = if (gridState.canScrollBackward) state.location.address else "",
                leading = {
                    BaseIconButton(
                        iconRes = Drawables.icon_back,
                        color = BaseTheme.palette.neutral900,
                        onClick = { navigateBack() }
                    )
                }
            )
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()

        ) {
            LazyVerticalGrid(
                modifier = Modifier.padding(bottom = BaseTheme.dimens.dp48),
                state = gridState,
                columns = GridCells.Fixed(2),
            ) {
                item(
                    span = { GridItemSpan(maxLineSpan) }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = BaseTheme.dimens.dp16)
                    ) {
                        BaseText(
                            text = stringResource(Strings.app_name),
                            style = BaseTheme.style.s32Medium,
                            color = BaseTheme.palette.green200
                        )

                        Spacer(BaseTheme.dimens.dp8)

                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
                            ) {
                                Icon(
                                    painter = painterResource(Drawables.icon_location),
                                    contentDescription = null,
                                    tint = BaseTheme.palette.green200
                                )

                                BaseText(
                                    text = state.location.address,
                                    style = BaseTheme.style.s14Medium
                                )

                            }

                            RatingText(rating = state.location.overallRating)


                        }

                        Spacer(BaseTheme.dimens.dp12)

                        BaseText(
                            text = state.location.description
                        )

                        Spacer(BaseTheme.dimens.dp12)

                        AsyncImage(
                            model = state.location.imageUrl,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(BaseTheme.dimens.location_restaurant_image_height)
                                .clip(RoundedCornerShape(BaseTheme.dimens.dp16))
                        )
                    }

                }

                item(span = { GridItemSpan(maxLineSpan) }) {
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(top = BaseTheme.dimens.dp16))
                }


                item(span = { GridItemSpan(maxLineSpan) }) {


                    state.dishes.items.ifEmpty { null }?.let {
                        BaseText(
                            text = stringResource(Strings.home_location_specialty_dishes),
                            style = BaseTheme.style.s20Medium,
                            modifier = Modifier
                                .padding(horizontal = BaseTheme.dimens.dp16)
                                .padding(bottom = BaseTheme.dimens.dp16)
                        )
                    }

                }

                if (state.isLoading && state.dishes.items.isEmpty()) {
                    items(6, key = { "loading_dish_$it" }) {
                        DishContainer(
                            onClick = {},
                            dish = MenuDishModel.mock,
                            isLoading = true
                        )
                    }
                }

                paginatedItems(
                    contentItems = state.dishes.items,
                    isLoadingMore = state.dishes.isLoading,
                    key = { index, dish -> 
                        if (dish.id.isEmpty()) "dish_$index" else "dish_${dish.id}" 
                    },
                    columns = 2

                ) { dish, _ ->
                    DishContainer(
                        onClick = {
                            postIntent(LocationContract.Intent.SelectDish(it))

                        },
                        dish = dish,
                    )
                }

                item(span = { GridItemSpan(maxLineSpan) }) {
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(top = BaseTheme.dimens.dp16))
                }


                item(span = { GridItemSpan(maxLineSpan) }) {

                    if (state.reviews.items.isEmpty() && state.reviews.hasLoaded && !state.reviews.isLoading) {

                        CardContainer(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = BaseTheme.dimens.dp16)
                                .padding(bottom = BaseTheme.dimens.dp16),
                        ) {

                            BaseText(
                                text = stringResource(Strings.location_customer_reviews),
                                style = BaseTheme.style.s20Medium,
                                modifier = Modifier
                            )
                            androidx.compose.foundation.layout.Spacer(
                                modifier = Modifier.padding(
                                    top = BaseTheme.dimens.dp12
                                )
                            )
                            NoContentContainer(
                                title = stringResource(Strings.location_no_reviews),
                                description = stringResource(Strings.location_no_reviews_description),
                                iconRes = Drawables.icon_no_reservation
                            )
                        }


                    } else {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = BaseTheme.dimens.dp16)
                        ) {
                            BaseText(
                                text = stringResource(Strings.location_customer_reviews),
                                style = BaseTheme.style.s20Medium,
                            )

                            Spacer(BaseTheme.dimens.dp20)

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
                            ) {

                                FilterTag(
                                    tag = stringResource(Strings.location_filter_service),
                                    isSelected = state.reviewType == ReviewUiType.SERVICE_QUALITY,
                                    onSelected = {
                                        postIntent(
                                            LocationContract.Intent.FilterReviews(
                                                ReviewUiType.SERVICE_QUALITY
                                            )
                                        )

                                    }
                                )

                                FilterTag(
                                    tag = stringResource(Strings.location_filter_cuisine),
                                    isSelected = state.reviewType == ReviewUiType.CUISINE_EXPERIENCE,
                                    onSelected = {
                                        postIntent(
                                            LocationContract.Intent.FilterReviews(
                                                ReviewUiType.CUISINE_EXPERIENCE
                                            )
                                        )
                                    }
                                )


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
                                    items = SortUiType.entries,
                                    selectedItem = state.sortType,
                                    itemLabel = { stringResource(it.title) },
                                    onItemSelected = {
                                        postIntent(LocationContract.Intent.SortReviews(it))

                                    }
                                )
                            }

                            Spacer(BaseTheme.dimens.dp12)


                        }

                    }

                }

                if (
                    state.reviews.items.isEmpty() && !state.reviews.hasLoaded &&
                    state.reviews.isLoading

                ) {
                    items(
                        6,
                        span = { GridItemSpan(maxLineSpan) },
                        key = { "loading_review_$it" }
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(
                                    top = BaseTheme.dimens.dp12,
                                )
                                .padding(horizontal = BaseTheme.dimens.dp16)

                        ) {
                            ReviewContainer(
                                review = ReviewModel.mock,
                                isLoading = true
                            )
                        }


                    }
                }

                paginatedItems(
                    contentItems = state.reviews.items,
                    isLoadingMore = state.reviews.isLoading,
                    key = { index, review -> 
                        if (review.id.isEmpty()) "review_$index" else "review_${review.id}" 
                    },
                    columns = 1,
                    spans = 2

                ) { review, _ ->
                    ReviewContainer(review)
                }


            }

            if (accountInfo.role != AuthenticationRole.WAITER) {
                BaseButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = BaseTheme.dimens.dp16)
                        .align(Alignment.BottomStart)
                        .navigationBarsPadding(),
                    text = stringResource(Strings.book_table_title),
                    onClick = {
                        navigateBookTable()
                    }
                )
            }


        }

        AnimatedVisibility(
            visible = state.selectedDishId.isNotEmpty(),

            ) {
            DishDetailsSheet(
                dish = state.selectedDish,
                sheetState = sheetState,
                onDismiss = {
                    postIntent(LocationContract.Intent.ClearDish)
                }
            )
        }


    }

}