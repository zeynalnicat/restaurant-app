package com.example.greentasty.feature.dashboard.cart.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.cart.presentation.components.NotSubmittedSection
import com.example.greentasty.feature.dashboard.cart.presentation.components.SubmittedSection
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun CartContent(
    state: CartContract.State,
    postIntent: (CartContract.Intent) -> Unit,
    navigateReservations: () -> Unit
) {

    val scrollState = rememberScrollState()


    LaunchedEffect(Unit) {
        postIntent(CartContract.Intent.FetchOrders)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(BaseTheme.dimens.dp16)
            .verticalScroll(scrollState)
    ) {

        BaseText(
            text = stringResource(Strings.cart_title),
            style = BaseTheme.style.s32Medium,
        )

        Spacer(BaseTheme.dimens.dp24)

        if (state.cart.draftOrders.isEmpty() && state.cart.submittedOrders.isEmpty()) {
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

        state.cart.draftOrders.ifEmpty { null }?.let {

            NotSubmittedSection(
                state = state,
                postIntent = postIntent
            )

            Spacer(BaseTheme.dimens.dp16)
        }

        state.cart.submittedOrders.ifEmpty { null }?.let {
            SubmittedSection(
                state = state,
                postIntent = postIntent
            )
        }


    }
}
