package com.example.greentasty.feature.dashboard.cart.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.util.toCleanString
import com.example.greentasty.feature.dashboard.cart.presentation.CartContract
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun NotSubmittedOrderContainer(
    state: CartContract.State,
    postIntent: (CartContract.Intent) -> Unit,
) {

    state.cart.draftOrders.forEachIndexed { index, cartModel ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {


            BaseText(
                text = stringResource(Strings.cart_not_submitted_order_no, (index + 1).toString()),
            )

            Spacer(BaseTheme.dimens.dp12)

            BaseText(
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

            Spacer(BaseTheme.dimens.dp16)

            cartModel.items.forEach {
                NotSubmittedDishContainer(
                    cartDishModel = it,
                    postIntent = postIntent,
                    reservationId = cartModel.reservationId
                )
                Spacer(BaseTheme.dimens.dp8)

            }


            Spacer(BaseTheme.dimens.dp8)
            BaseButton(
                modifier = Modifier.fillMaxWidth(),
                style = ButtonStyle.Secondary,
                leadingIconRes = Drawables.icon_plus,
                text = stringResource(Strings.cart_add_dishes),
                onClick = {
                    postIntent(CartContract.Intent.AddDish(cartModel.reservationId, cartModel.locationId))
                }
            )

            Spacer(BaseTheme.dimens.dp10)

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
                    text = stringResource(Strings.common_price, cartModel.totalPrice.toCleanString()),
                    style = BaseTheme.style.s20Medium,
                )
            }

            Spacer(BaseTheme.dimens.dp16)

            BaseButton(
                modifier = Modifier.fillMaxWidth(),
                style = ButtonStyle.Primary,
                text = stringResource(Strings.cart_submit_pre_order),
                onClick = {
                    postIntent(CartContract.Intent.SubmitOrder(cartModel.reservationId))
                }
            )

            Spacer(BaseTheme.dimens.dp16)

        }


    }


}

