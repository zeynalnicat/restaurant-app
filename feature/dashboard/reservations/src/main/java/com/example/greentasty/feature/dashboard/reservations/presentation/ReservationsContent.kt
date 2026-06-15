package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationsContent(
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit
) {

    LaunchedEffect(Unit) {
        postIntent(ReservationsContract.Intent.GetReservations)
    }


    LazyColumn(
        modifier = Modifier.fillMaxSize()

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
                NoContentContainer(
                    title = stringResource(Strings.reservation_no_content),
                    description = stringResource(Strings.reservation_no_content_description),
                    iconRes = Drawables.icon_no_reservation,
                    action = {},
                    actionTitle = stringResource(Strings.book_table_title)

                )
            }

        } else {
            items(state.reservations.size, key = { index -> state.reservations[index].reservationId }) { index ->
                val reservation = state.reservations[index]


            }
        }


    }
}
