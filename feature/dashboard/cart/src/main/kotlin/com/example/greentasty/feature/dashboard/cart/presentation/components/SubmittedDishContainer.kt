package com.example.greentasty.feature.dashboard.cart.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.presentation.CartContract
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import util.toCleanString


@Composable
fun SubmittedDishContainer(
    cartModel: CartModel,
    postIntent: (CartContract.Intent) -> Unit,
) {

    CardContainer(
        vertical = Arrangement.spacedBy(BaseTheme.dimens.dp8),
        modifier = Modifier.fillMaxWidth()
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
                    cartModel.orderNumber,
                    cartModel.locationAddress,
                    cartModel.tableNumber,
                    cartModel.date,
                    cartModel.timeFrom,
                    cartModel.timeTo
                ),
            )

            BaseIconButton(
                iconRes = Drawables.icon_more,
                onClick = {}
            )
        }

        cartModel.dishes.forEach {
            OrderItemRow(
                name = it.name,
                quantity = it.quantity,
                price = it.price.toString()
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
                text = "${cartModel.totalPayment.toCleanString()}$",
                style = BaseTheme.style.s14Medium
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
        modifier = Modifier
            .fillMaxWidth(),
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