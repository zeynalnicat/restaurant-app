package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.feature.dashboard.shared.components.GuestPicker
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditReservationBottomSheet(
    sheetState: SheetState,
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit,
) {

    BaseBottomSheet(
        sheetState = sheetState,
        onDismissRequest = { postIntent(ReservationsContract.Intent.CloseEditReservationSheet) },
    ) {
        val editedReservation = state.editedReservationModel ?: return@BaseBottomSheet

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = BaseTheme.dimens.dp16)
                .padding(bottom = BaseTheme.dimens.dp24),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(Strings.reservations_edit),
                    style = BaseTheme.style.s20Medium,
                    modifier = Modifier.weight(1f),
                )
                BaseIconButton(
                    iconRes = Drawables.icon_cancel,
                    color = BaseTheme.palette.neutral900,
                    onClick = { postIntent(ReservationsContract.Intent.CloseEditReservationSheet) },
                )
            }

            BaseText(
                text = editedReservation.displayDate + " \u00B7 " + editedReservation.locationName,
                style = BaseTheme.style.s16Medium,
                color = BaseTheme.palette.label,
            )


            GuestPicker(
                count = state.editReservationForm.guestCount,
                onCountChanged = { postIntent(ReservationsContract.Intent.EditReservationGuestCountChanged(it)) },
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4),
            ) {
                Text(
                    text = stringResource(Strings.reservation_modal_time_title),
                    style = BaseTheme.style.s20Medium,
                    color = BaseTheme.palette.neutral900,
                )
                Text(
                    text = stringResource(Strings.reservation_modal_time_description),
                    style = BaseTheme.style.s14Regular,
                    color = BaseTheme.palette.neutral900,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12),
            ) {

                BaseDropdown(
                    items = state.availableTimeSlots,
                    selectedItem = state.editReservationForm.selectedSlot,
                    onItemSelected = { postIntent(ReservationsContract.Intent.EditReservationTimeSelected(it)) },
                    label = stringResource(Strings.reservation_modal_from_label),
                    itemLabel = { it.from },
                    placeholder = "--:--",
                    leadingIcon = ImageVector.vectorResource(Drawables.icon_clock),
                    modifier = Modifier.weight(1f),
                )

                BaseDropdown(
                    items = state.availableTimeSlots,
                    selectedItem = state.editReservationForm.selectedSlot,
                    onItemSelected = {},
                    label = stringResource(Strings.reservation_modal_to_label),
                    itemLabel = { it.to },
                    placeholder = "--:--",
                    leadingIcon = ImageVector.vectorResource(Drawables.icon_clock),
                    enabled = false,
                    modifier = Modifier.weight(1f),
                )
            }

            BaseButton(
                text = stringResource(Strings.common_edit),
                onClick = { postIntent(ReservationsContract.Intent.SubmitEditReservation) },
                modifier = Modifier.fillMaxWidth(),
            )


        }

    }
}


@OptIn(ExperimentalMaterial3Api::class)
@DefaultPreview
@Composable
private fun EditReservationBottomSheetPreview() {

    val sheetState = rememberModalBottomSheetState()
    EditReservationBottomSheet(
        sheetState = sheetState,
        state = ReservationsContract.State(
            guestCount = 2,
        ),
        postIntent = {}

    )
}