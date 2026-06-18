package com.example.greentasty.feature.dashboard.cart.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.cart.presentation.CartContract
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun NotSubmittedSection(
    state: CartContract.State,
    postIntent: (CartContract.Intent) -> Unit,
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        BaseText(
            text = stringResource(Strings.cart_not_submitted_orders),
            style = BaseTheme.style.s16Medium,
        )

        NotSubmittedOrderContainer(
            state = state,
            postIntent = postIntent
        )

    }

}