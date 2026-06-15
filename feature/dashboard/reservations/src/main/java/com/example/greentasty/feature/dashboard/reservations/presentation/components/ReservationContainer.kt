package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationActions
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun ReservationContainer(
    reservationsModel: ReservationsModel
) {

    CardContainer(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatusContainer(
                reservationsModel.status
            )

            BaseIconButton(
                color = BaseTheme.palette.neutral900,
                iconRes = Drawables.icon_delete,
                onClick = {}
            )

        }

        Spacer(BaseTheme.dimens.dp12)

        IconText(
            iconRes = Drawables.icon_location,
            text = reservationsModel.locationName
        )

        Spacer(BaseTheme.dimens.dp8)

        IconText(
            iconRes = Drawables.icon_calendar,
            text = reservationsModel.date
        )

        Spacer(BaseTheme.dimens.dp8)

        IconText(
            iconRes = Drawables.icon_clock,
            text = reservationsModel.timeFrom + " - " + reservationsModel.timeTo
        )

        Spacer(BaseTheme.dimens.dp8)

        IconText(
            iconRes = Drawables.icon_people,
            text = reservationsModel.guests.toString() + " guests"
        )

        Spacer(BaseTheme.dimens.dp8)
        IconText(
            iconRes = Drawables.icon_table,
            text = "Table " + reservationsModel.tableNumber
        )

        Spacer(BaseTheme.dimens.dp16)

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
        ) {
            reservationsModel.availableActions.forEach {
                   when(it){
                       ReservationActions.CANCEL -> {
                           BaseButton(
                               modifier = Modifier.fillMaxWidth(),
                               text = it.title,
                               onClick = {}
                           )
                       }
                       ReservationActions.EDIT -> {
                           BaseButton(
                               style = ButtonStyle.Secondary,
                               modifier = Modifier.fillMaxWidth(),
                               text = it.title,
                               onClick = {}
                           )
                       }

                       ReservationActions.LEAVE_FEEDBACK -> {
                           BaseButton(
                               style = ButtonStyle.Secondary,
                               modifier = Modifier.fillMaxWidth(),
                               text = it.title,
                               onClick = {}
                           )

                       }
                       ReservationActions.UPDATE_FEEDBACK -> {
                           BaseButton(
                               style = ButtonStyle.Secondary,
                               modifier = Modifier.fillMaxWidth(),
                               text = it.title,
                               onClick = {}
                           )
                       }
                   }

            }
        }


    }

}


@DefaultPreview
@Composable
private fun ReservationContainerPreview() {
    ReservationContainer(
        reservationsModel = ReservationsModel.mock
    )
}


