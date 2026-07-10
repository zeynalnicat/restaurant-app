package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.feature.dashboard.reservations.presentation.mapper.toCardUiModel
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationList(
    modifier: Modifier = Modifier,
    hasLoaded: Boolean,
    reservations: List<ReservationsContract.ReservationListItem>,
    onNoContentAction: () -> Unit,
    isWaiter: Boolean = false,
    navigateMenu: (String, String)->Unit,
    navigateCart: (String) -> Unit,
    postIntent: (ReservationsContract.Intent) -> Unit,
    showSummary: Boolean = false,
    reservationCount: Int = 0,
    reservationDate: String = "",
    reservationTime: String = "",
) {
    when {
        !hasLoaded -> {
            Box(modifier = modifier)
        }  // To show empty space when loading

        reservations.isEmpty() -> {
            val description =
                stringResource(if (isWaiter) Strings.reservation_waiter_no_content_description else Strings.reservation_no_content_description)
            Box(
                modifier = modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                NoContentContainer(
                    title = stringResource(Strings.reservation_no_content),
                    description = description,
                    iconRes = Drawables.icon_no_reservation,
                    action = onNoContentAction,
                    actionTitle = if (isWaiter) null else stringResource(Strings.book_table_title)
                )
            }
        }

        else -> LazyColumn(
            modifier = modifier,
            contentPadding = PaddingValues(vertical = BaseTheme.dimens.dp16),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp16)
        ) {
            if (isWaiter && showSummary) {
                item {
                    ReservationManagementBar(
                        reservationCount = reservationCount,
                        reservationDate = reservationDate,
                        reservationTime = reservationTime
                    )
                }
            }

            items(
                items = reservations,
                key = { item ->
                    when (item) {
                        is ReservationsContract.ReservationListItem.User -> item.data.reservationId
                        is ReservationsContract.ReservationListItem.Waiter -> item.data.reservationId
                    }
                }
            ) { item ->
                val cardModel = when (item) {
                    is ReservationsContract.ReservationListItem.User -> item.data.toCardUiModel()
                    is ReservationsContract.ReservationListItem.Waiter -> item.data.toCardUiModel()
                }
                ReservationContainer(
                    model = cardModel,
                    navigateMenu = navigateMenu,
                    postIntent = postIntent,
                    navigateCart =navigateCart
                )
            }
        }
    }
}

@DefaultPreview
@Composable
private fun ReservationListPreview() {
    ReservationList(
        reservations = emptyList(),
        onNoContentAction = {},
        hasLoaded = true,
        navigateMenu = {_,_->},
        postIntent = {},
        navigateCart = {}
    )
}
