package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationStatus
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun StatusContainer(
    status: ReservationStatus
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(BaseTheme.dimens.dp16)),
        color = when (status) {
            ReservationStatus.RESERVED -> BaseTheme.palette.orange100
            ReservationStatus.CANCELLED -> BaseTheme.palette.red100
            ReservationStatus.COMPLETED -> BaseTheme.palette.green100
            ReservationStatus.IN_PROGRESS -> BaseTheme.palette.blue100
            ReservationStatus.FINISHED -> BaseTheme.palette.green100
            ReservationStatus.UNKNOWN -> BaseTheme.palette.neutral400
        }
    ) {
        BaseText(
            modifier = Modifier.padding(
                 horizontal = BaseTheme.dimens.dp16, vertical = BaseTheme.dimens.dp4
            ),
            text = stringResource(status.title),
            style = BaseTheme.style.s12Regular,
        )

    }
}


@DefaultPreview
@Composable
private fun StatusContainerPreview() {
    Column(
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
    ) {
        StatusContainer(status = ReservationStatus.RESERVED)
        StatusContainer(status = ReservationStatus.CANCELLED)
        StatusContainer(status = ReservationStatus.COMPLETED)
        StatusContainer(status = ReservationStatus.IN_PROGRESS)
        StatusContainer(status = ReservationStatus.FINISHED)
        StatusContainer(status = ReservationStatus.UNKNOWN)
    }
}