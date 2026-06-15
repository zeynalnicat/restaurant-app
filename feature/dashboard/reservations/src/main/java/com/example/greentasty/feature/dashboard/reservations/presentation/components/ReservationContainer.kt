package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationActions
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.base.BaseIconButton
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
            modifier = Modifier.fillMaxWidth()
        ) {
            StatusContainer(
                reservationsModel.status
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
            ) {
                reservationsModel.availableActions.forEach {
                    when(it){
                        ReservationActions.CANCEL -> {
                            BaseIconButton(
                                iconRes = Drawables.icon_delete
                            ) {

                            }
                        }
                        ReservationActions.EDIT -> {

                        }

                    }

                }
            }

        }


    }
}