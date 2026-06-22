package com.example.greentasty.feature.dashboard.cart.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.cart.presentation.CartContract
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun SubmittedSection(
    state: CartContract.State,
    postIntent: (CartContract.Intent) -> Unit,
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        BaseText(
            text = stringResource(Strings.cart_submitted_orders),
            style = BaseTheme.style.s16Medium,
        )

        BaseText(
            text = stringResource(Strings.cart_submitted_orders_description),
            color = BaseTheme.palette.label
        )

        Spacer(BaseTheme.dimens.dp12)

        state.cart.submittedOrders.forEachIndexed { index, model ->
            SubmittedDishContainer(
                index = index,
                cartModel = model,
                postIntent = postIntent
            )
            Spacer(BaseTheme.dimens.dp12)

        }


    }

}