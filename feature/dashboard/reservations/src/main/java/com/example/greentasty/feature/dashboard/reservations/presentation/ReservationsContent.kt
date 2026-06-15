package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationContainer
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationsContent(
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit,
    navigateBookTable: () -> Unit,
) {

    LaunchedEffect(Unit) {
        postIntent(ReservationsContract.Intent.GetReservations)
    }


    LazyColumn(
        contentPadding = PaddingValues(top = BaseTheme.dimens.dp16),
        modifier = Modifier
            .fillMaxSize()
            .padding(BaseTheme.dimens.dp16)

    ) {
        item {
            BaseText(
                text = stringResource(Strings.reservations_title),
                style = BaseTheme.style.s32Medium
            )


        }

        if (
            state.reservations.isEmpty()
        ) {
            item {
                Box(
                    modifier = Modifier.fillParentMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    NoContentContainer(
                        title = stringResource(Strings.reservation_no_content),
                        description = stringResource(Strings.reservation_no_content_description),
                        iconRes = Drawables.icon_no_reservation,
                        action = navigateBookTable,
                        actionTitle = stringResource(Strings.book_table_title)

                    )
                }
            }

        } else {
            items(
                state.reservations.size,
                key = { index -> state.reservations[index].reservationId }) { index ->
                val reservation = state.reservations[index]

                ReservationContainer(
                    reservationsModel = reservation
                )

                Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))


            }
        }


    }
}

