package com.example.greentasty.feature.dashboard.cart.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.util.toCleanString
import com.example.greentasty.feature.dashboard.cart.domain.model.CartDishModel
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.presentation.components.NotSubmittedDishContainer
import com.example.greentasty.feature.dashboard.cart.presentation.components.NotSubmittedSection
import com.example.greentasty.feature.dashboard.cart.presentation.components.SubmittedSection
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BasePullToRefresh
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartContent(
    state: CartContract.State,
    postIntent: (CartContract.Intent) -> Unit,
    navigateReservations: () -> Unit,
    navigateBack: () -> Unit
) {

    val scrollState = rememberScrollState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)




    BasePullToRefresh(
        isRefreshing = state.isLoading && (state.cart.draftOrders.isNotEmpty() || state.cart.submittedOrders.isNotEmpty()),
        onRefresh = { postIntent(CartContract.Intent.Refresh) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(BaseTheme.dimens.dp16)
                .statusBarsPadding()
                .verticalScroll(scrollState)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp16),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (state.filterByReservationId.isNotEmpty()) {
                    BaseIconButton(
                        onClick = navigateBack,
                        iconRes = Drawables.icon_back,
                        color = BaseTheme.palette.neutral900
                    )
                }
                BaseText(
                    text = stringResource(Strings.cart_title),
                    style = BaseTheme.style.s32Medium,
                )
            }



            Spacer(BaseTheme.dimens.dp24)

            if (state.cart == CartModel.EMPTY && !state.isLoading) {
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    NoContentContainer(
                        title = stringResource(Strings.cart_empty_title),
                        description = stringResource(Strings.cart_empty_description),
                        iconRes = Drawables.empty_cart,
                        action = navigateReservations,
                        actionTitle = stringResource(Strings.cart_go_reservations)

                    )
                }
            }

            if (
                state.isLoading && (state.cart.draftOrders.isEmpty() && state.cart.submittedOrders.isEmpty())
            ) {
                repeat(6) {
                    NotSubmittedDishContainer(
                        cartDishModel = CartDishModel.mock,
                        postIntent = postIntent,
                        reservationId = "",
                        isLoading = true
                    )

                    Spacer(BaseTheme.dimens.dp16)
                }
            }

            state.cart.draftOrders.ifEmpty { null }?.let {

                NotSubmittedSection(
                    state = state,
                    postIntent = postIntent,
                )

                Spacer(BaseTheme.dimens.dp16)
            }

            state.cart.submittedOrders.ifEmpty { null }?.let {
                SubmittedSection(
                    state = state,
                    postIntent = postIntent
                )
            }

            AnimatedVisibility(
                visible = state.selectedPreOrder != null
            ) {
                state.selectedPreOrder?.let { selected ->
                    BaseBottomSheet(
                        onDismissRequest = { postIntent(CartContract.Intent.ClearEditPreOrder) },
                        sheetState = sheetState

                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    BaseTheme.dimens.dp16
                                )
                        ) {

                            selected.items.forEach {
                                NotSubmittedDishContainer(
                                    cartDishModel = it,
                                    postIntent = postIntent,
                                    reservationId = selected.reservationId,
                                    isDraftOrder = false
                                )
                                Spacer(BaseTheme.dimens.dp8)

                            }


                            Spacer(BaseTheme.dimens.dp8)
//                            BaseButton(
//                                modifier = Modifier.fillMaxWidth(),
//                                style = ButtonStyle.Secondary,
//                                leadingIconRes = Drawables.icon_plus,
//                                text = stringResource(Strings.cart_add_dishes),
//                                onClick = {}
//                            )

//                            Spacer(BaseTheme.dimens.dp10)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                BaseText(
                                    text = stringResource(Strings.cart_total_payment),
                                    style = BaseTheme.style.s14Medium,
                                )

                                Spacer(BaseTheme.dimens.dp16)

                                BaseText(
                                    text = stringResource(Strings.common_price, selected.totalPrice.toCleanString()),
                                    style = BaseTheme.style.s20Medium,
                                )
                            }
                        }
                    }
                }
            }


        }
    }

}
