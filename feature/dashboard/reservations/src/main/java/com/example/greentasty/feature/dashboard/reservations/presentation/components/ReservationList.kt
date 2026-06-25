package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationsModel
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationList(
    modifier: Modifier = Modifier,
    hasLoaded: Boolean,
    reservations: List<UserReservationsModel>,
    onNoContentAction: () -> Unit,
    isWaiter: Boolean = false
) {
    when {
        !hasLoaded -> {
            Box(modifier = Modifier.fillMaxSize())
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
            items(
                items = reservations,
                key = { it.reservationId }
            ) { reservation ->
                ReservationContainer(
                    userReservationsModel = reservation
                )
            }
        }
    }
}

@DefaultPreview
@Composable
private fun ReservationListPreview() {
    ReservationList(
        reservations = List(3) { UserReservationsModel.mock.copy(reservationId = it.toString()) },
        onNoContentAction = {},
        hasLoaded = true
    )
}
