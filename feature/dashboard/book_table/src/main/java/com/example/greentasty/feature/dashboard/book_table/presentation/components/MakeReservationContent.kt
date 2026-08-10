package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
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
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.shared.components.GuestPicker
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseFieldPlaceholder
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.greentasty.uikit.foundation.constants.DefaultPreview

@Composable
fun MakeReservationContent(
    table: TableModel,
    guestCount: Int,
    endTime: String,
    selectedSlot: TimeSlotModel?,
    onClose: () -> Unit,
    onGuestsChanged: (Int) -> Unit,
    onSlotChanged: (TimeSlotModel) -> Unit,
    onMakeReservation: () -> Unit,
    editReservationId:String,
    modifier: Modifier = Modifier,

) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = BaseTheme.dimens.dp16)
            .padding(bottom = BaseTheme.dimens.dp32)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            BaseText(
                text = if(editReservationId.isEmpty()) stringResource(Strings.reservation_modal_title) else stringResource(Strings.reservations_edit),
                style = BaseTheme.style.s20Medium,
                color = BaseTheme.palette.neutral900,
                modifier = Modifier.align(Alignment.CenterStart)
            )

            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .testTag("closeModalButton")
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

        ReservationSummary(
            locationAddress = table.locationAddress,
            tableNumber = table.tableNumber,
            date = table.date
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp24))

        ModalSectionHeader(
            title = stringResource(Strings.reservation_modal_guests_title),
            description = stringResource(Strings.reservation_modal_guests_description),
            subDescription = stringResource(Strings.reservation_table_capacity, table.capacity)
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))

        GuestPicker(
            count = guestCount,
            onCountChanged = onGuestsChanged,
            borderColor = BaseTheme.palette.neutral200,
            iconColor = BaseTheme.palette.green200,
            maxCount = table.capacity
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp24))

        ModalSectionHeader(
            title = stringResource(Strings.reservation_modal_time_title),
            description = stringResource(Strings.reservation_modal_time_description)
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))

        BaseText(
            text = stringResource(Strings.reservation_modal_from_label),
            style = BaseTheme.style.s14Medium,
            color = BaseTheme.palette.neutral900
        )
        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp8))
        BaseDropdown(
            items = table.availableSlots,
            selectedItem = selectedSlot,
            onItemSelected = onSlotChanged,
            itemLabel = { it.from },
            leadingIcon = ImageVector.vectorResource(Drawables.icon_clock)
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))

        BaseText(
            text = stringResource(Strings.reservation_modal_to_label),
            style = BaseTheme.style.s14Medium,
            color = BaseTheme.palette.neutral900
        )
        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp8))
        BaseFieldPlaceholder(
            label = endTime,
            icon = ImageVector.vectorResource(Drawables.icon_clock),
            enabled = false,
            onClick = {}
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp32))

        BaseButton(
            text = if(editReservationId.isEmpty()) stringResource(Strings.reservation_modal_title) else stringResource(
                Strings.common_edit),
            onClick = onMakeReservation,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reserveButton")
        )
    }
}


@DefaultPreview
@Composable
private fun MakeReservationContentPreview() {
    val sampleSlot = TimeSlotModel(
        from = "18:00",
        to = "20:00",
        timeSlotId = "1a"
    )
    val sampleTable = TableModel(
        locationAddress = "123 Green St, Springfield",
        tableNumber = 3,
        date = "2026-06-15",
        capacity = 6,
        availableSlots = listOf(sampleSlot),
        tableId = "",
        imageUrl = ""
    )

    MakeReservationContent(
        table = sampleTable,
        guestCount = 2,
        endTime = sampleSlot.to,
        selectedSlot = sampleSlot,
        onClose = {},
        onGuestsChanged = {},
        onSlotChanged = {},
        onMakeReservation = {},
        modifier = Modifier,
        editReservationId = ""
    )
}


