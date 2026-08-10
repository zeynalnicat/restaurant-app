package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationConfirmedContent(
    reservation: ConfirmedReservationModel,
    onClose: () -> Unit,
    onCancel: (String) -> Unit,
    onEdit: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = BaseTheme.dimens.dp16)
            .padding(bottom = BaseTheme.dimens.dp16),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            BaseText(
                text = stringResource(Strings.reservation_confirmed_title),
                style = BaseTheme.style.s20Medium,
                color = BaseTheme.palette.neutral900,
                modifier = Modifier.align(Alignment.CenterStart)
            )

            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(bottom = BaseTheme.dimens.dp8)
            ) {
                Icon(
                    painter = painterResource(Drawables.icon_plus),
                    contentDescription = stringResource(Strings.reservation_modal_close_content_description),
                    tint = BaseTheme.palette.neutral900,
                    modifier = Modifier
                        .size(BaseTheme.dimens.dp24)
                        .rotate(45f)
                )
            }
        }

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))

        Image(
            painter = painterResource(Drawables.logo),
            contentDescription = null,
            modifier = Modifier.size(BaseTheme.dimens.dp48)
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp12))

        BaseText(
            text = stringResource(Strings.reservation_confirmed_restaurant_name),
            style = BaseTheme.style.s24Medium,
            color = BaseTheme.palette.green200
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
        ) {
            Icon(
                painter = painterResource(Drawables.icon_location),
                contentDescription = null,
                tint = BaseTheme.palette.green200,
                modifier = Modifier.size(BaseTheme.dimens.dp16)
            )
            BaseText(
                text = reservation.locationAddress,
                style = BaseTheme.style.s14Medium,
                color = BaseTheme.palette.neutral900
            )
        }

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp24))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = BaseTheme.palette.neutral0,
                    shape = RoundedCornerShape(BaseTheme.dimens.dp16)
                )
                .padding(BaseTheme.dimens.dp16),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
        ) {
            DetailItem(
                icon = ImageVector.vectorResource(Drawables.icon_calendar),
                text = reservation.date
            )
            DetailItem(
                icon = ImageVector.vectorResource(Drawables.icon_clock),
                text = "${reservation.timeFrom} - ${reservation.timeTo}"
            )
            DetailItem(
                icon = ImageVector.vectorResource(Drawables.icon_people),
                text = "${reservation.guests} people"
            )
            DetailItem(
                icon = ImageVector.vectorResource(Drawables.icon_table),
                text = "Table #${reservation.tableNumber}"
            )
        }

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))

        BaseText(
            text = stringResource(Strings.reservation_confirmed_modify_note),
            style = BaseTheme.style.s14Regular,
            color = BaseTheme.palette.neutral900,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp10))

        BaseButton(
            text = stringResource(Strings.reservation_confirmed_edit_button),
            onClick = {
                onEdit(reservation.reservationId)
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("editReservationButton")
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp8))

        BaseButton(
            text = stringResource(Strings.reservation_confirmed_cancel_button),
            onClick = {
                onCancel(reservation.reservationId)
            },
            style = ButtonStyle.Secondary,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("cancelReservationButton")
        )
    }
}

@Composable
private fun DetailItem(
    icon: ImageVector,
    text: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BaseTheme.palette.green200,
            modifier = Modifier.size(BaseTheme.dimens.dp16)
        )
        BaseText(
            text = text,
            style = BaseTheme.style.s14Medium,
            color = BaseTheme.palette.neutral900
        )
    }
}

@DefaultPreview
@Composable
private fun ReservationConfirmedContentPreview() {
    ReservationConfirmedContent(
        reservation = ConfirmedReservationModel(
            reservationId = "1",
            locationName = "Green & Tasty",
            locationAddress = "48 Rustaveli Avenue",
            date = "Oct 14, 2024",
            timeFrom = "12:15 p.m.",
            timeTo = "1:45 p.m.",
            guests = 4,
            tableNumber = 1,
            status = "Confirmed"
        ),
        onClose = {

        },
        onCancel = {},
        onEdit = {}
    )
}
