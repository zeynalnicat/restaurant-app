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
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationList(
    modifier: Modifier = Modifier,
    reservations: List<ReservationsModel>,
    onNoContentAction: () -> Unit,
    navigateMenu: (String, String)->Unit,
    postIntent: (ReservationsContract.Intent) -> Unit,
) {
    if (reservations.isEmpty()) {
        Box(
            modifier = modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            NoContentContainer(
                title = stringResource(Strings.reservation_no_content),
                description = stringResource(Strings.reservation_no_content_description),
                iconRes = Drawables.icon_no_reservation,
                action = onNoContentAction,
                actionTitle = stringResource(Strings.book_table_title)
            )
        }
    } else {
        LazyColumn(
            modifier = modifier,
            contentPadding = PaddingValues(vertical = BaseTheme.dimens.dp16),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp16)
        ) {
            items(
                items = reservations,
                key = { it.reservationId }
            ) { reservation ->
                ReservationContainer(
                    reservationsModel = reservation,
                    navigateMenu = navigateMenu,
                    postIntent = postIntent,
                )
            }
        }
    }
}

@DefaultPreview
@Composable
private fun ReservationListPreview() {
    ReservationList(
        reservations = List(3) { ReservationsModel.mock.copy(reservationId = it.toString()) },
        onNoContentAction = {},
        navigateMenu = {_,_->},
        postIntent = {},
    )
}
