package com.example.greentasty.feature.dashboard.cart.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.zIndex
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.util.toCleanString
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel
import com.example.greentasty.feature.dashboard.cart.presentation.CartContract
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.ConfirmationDialog
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.modifier.shimmer
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun SubmittedDishContainer(
    index: Int,
    cartModel: OrderModel,
    postIntent: (CartContract.Intent) -> Unit,
    isLoading: Boolean = false
) {
    var menuVisible by remember { mutableStateOf(false) }

    var showCancelDialog by remember { mutableStateOf(false) }

    AnimatedVisibility(
        visible = showCancelDialog
    ) {
        ConfirmationDialog(
            onDismiss = { showCancelDialog = false },
            onConfirm = {
                postIntent(CartContract.Intent.CancelOrder(cartModel.reservationId))
                showCancelDialog = false
            },
            confirmationText = stringResource(Strings.cart_cancel_order_message, (index+1).toString()),
        )
    }


    Box(modifier = Modifier.fillMaxWidth()) {

        CardContainer(
            vertical = Arrangement.spacedBy(BaseTheme.dimens.dp8),
            modifier = Modifier.fillMaxWidth()
                .shimmer(isLoading)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                BaseText(
                    modifier = Modifier.weight(1f),
                    style = BaseTheme.style.s14Medium,
                    text = stringResource(
                        Strings.cart_pre_order_details,
                        (index + 1).toString(),
                        cartModel.locationName,
                        cartModel.tableNumber,
                        cartModel.date,
                        cartModel.time,
                    ),
                )

                BaseIconButton(
                    iconRes = Drawables.icon_more,
                    onClick = { menuVisible = !menuVisible },
                    color = BaseTheme.palette.neutral400
                )
            }

            cartModel.items.forEach {
                OrderItemRow(
                    name = it.name,
                    quantity = it.quantity,
                    price = stringResource(Strings.common_price,it.price.toCleanString())
                )
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                BaseText(
                    text = stringResource(Strings.cart_total_payment),
                )

                BaseText(
                    text = stringResource(Strings.common_price, cartModel.totalPrice.toCleanString()),
                    style = BaseTheme.style.s14Medium
                )
            }
        }


        AnimatedVisibility(
            visible = menuVisible,
            enter = fadeIn(tween(150)) + scaleIn(
                tween(150),
                transformOrigin = TransformOrigin(1f, 0f)
            ),
            exit = fadeOut(tween(100)) + scaleOut(
                tween(100),
                transformOrigin = TransformOrigin(1f, 0f)
            ),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = BaseTheme.dimens.dp56)
                .zIndex(10f)
        ) {
            SubmittedOrderActionMenu(
                onEdit = {
                    postIntent(CartContract.Intent.EditPreOrder(cartModel.reservationId))
                    menuVisible = false

                },
                onCancel = {
                    menuVisible = false
                    showCancelDialog = true

                }
            )
        }
    }
}


@Composable
private fun OrderItemRow(
    name: String,
    quantity: Int,
    price: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BaseText(
            text = "${quantity}x $name",
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        BaseText(
            text = price,
            style = BaseTheme.style.s14Medium,
            textAlign = TextAlign.End
        )
    }
}