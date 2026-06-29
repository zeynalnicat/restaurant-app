package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import com.example.greentasty.feature.dashboard.shared.components.GuestPicker
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDropdown
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewReservationBottomSheet(
    locationName: String,
    form: ReservationsContract.NewReservationForm,
    onIntent: (ReservationsContract.Intent) -> Unit,
    customerSuggestions: List<CustomerModel>,
    fromTimeSlots: List<TimeSlotModel>,
    tables: List<TableModel>,
    isCreateButtonEnabled: Boolean,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
) {
    BaseBottomSheet(
        onDismissRequest = { onIntent(ReservationsContract.Intent.CloseNewReservationSheet) },
        sheetState = sheetState,
        containerColor = BaseTheme.palette.neutral100,
        modifier = modifier,
    ) {
        NewReservationSheetContent(
            locationName = locationName,
            form = form,
            onIntent = onIntent,
            customerSuggestions = customerSuggestions,
            fromTimeSlots = fromTimeSlots,
            tables = tables,
            isCreateButtonEnabled = isCreateButtonEnabled,
        )
    }
}

@Composable
private fun NewReservationSheetContent(
    locationName: String,
    form: ReservationsContract.NewReservationForm,
    onIntent: (ReservationsContract.Intent) -> Unit,
    customerSuggestions: List<CustomerModel>,
    fromTimeSlots: List<TimeSlotModel>,
    tables: List<TableModel>,
    isCreateButtonEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = BaseTheme.dimens.dp16)
            .padding(bottom = BaseTheme.dimens.dp24),
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12),
    ) {
        // Header row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Strings.new_reservation_title),
                style = BaseTheme.style.s20Medium,
                modifier = Modifier.weight(1f),
            )
            BaseIconButton(
                iconRes = Drawables.icon_cancel,
                color = BaseTheme.palette.neutral900,
                onClick = { onIntent(ReservationsContract.Intent.CloseNewReservationSheet) },
            )
        }

        // Location row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(Drawables.icon_location),
                contentDescription = null,
                tint = BaseTheme.palette.green200,
                modifier = Modifier.size(BaseTheme.dimens.dp24),
            )
            Text(
                text = locationName,
                style = BaseTheme.style.s14Regular,
                color = BaseTheme.palette.neutral900,
            )
        }

        // Customer type options
        CustomerTypeOption(
            label = stringResource(Strings.new_reservation_visitor),
            selected = form.customerType == CustomerType.VISITOR,
            onClick = { onIntent(ReservationsContract.Intent.CustomerTypeChanged(CustomerType.VISITOR)) },
        )

        CustomerTypeOption(
            label = stringResource(Strings.new_reservation_existing_customer),
            selected = form.customerType == CustomerType.EXISTING_CUSTOMER,
            onClick = { onIntent(ReservationsContract.Intent.CustomerTypeChanged(CustomerType.EXISTING_CUSTOMER)) },
        )

        AnimatedVisibility(visible = form.customerType == CustomerType.EXISTING_CUSTOMER) {
            CustomerNameSection(
                value = form.customerName,
                onValueChange = { onIntent(ReservationsContract.Intent.CustomerNameChanged(it)) },
                suggestions = customerSuggestions,
                onSuggestionSelected = { onIntent(ReservationsContract.Intent.CustomerSuggestionSelected(it.fullName,it.id)) },
            )
        }

        // Guest picker
        GuestPicker(
            count = form.guestCount,
            onCountChanged = { onIntent(ReservationsContract.Intent.GuestCountChanged(it)) },
        )

        // Time section header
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

        // From / To dropdowns
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12),
        ) {
            BaseDropdown(
                items = fromTimeSlots,
                selectedItem = form.selectedSlot,
                onItemSelected = { onIntent(ReservationsContract.Intent.FromTimeSelected(it)) },
                label = stringResource(Strings.reservation_modal_from_label),
                itemLabel = { it.from },
                placeholder = "--:--",
                leadingIcon = ImageVector.vectorResource(Drawables.icon_clock),
                modifier = Modifier.weight(1f),
            )
            // "To" shows the end time of the selected slot (read-only)
            BaseDropdown(
                items = fromTimeSlots,
                selectedItem = form.selectedSlot,
                onItemSelected = {},
                label = stringResource(Strings.reservation_modal_to_label),
                itemLabel = { it.to },
                placeholder = "--:--",
                leadingIcon = ImageVector.vectorResource(Drawables.icon_clock),
                enabled = false,
                modifier = Modifier.weight(1f),
            )
        }

        // Table dropdown
        BaseDropdown(
            items = tables,
            selectedItem = form.selectedTable,
            onItemSelected = { onIntent(ReservationsContract.Intent.TableSelectedForNew(it)) },
            itemLabel = { "Table ${it.tableNumber}" },
            placeholder = stringResource(Strings.new_reservation_select_table),
            modifier = Modifier.fillMaxWidth(),
        )

        // Submit button
        BaseButton(
            text = stringResource(Strings.reservation_modal_title),
            onClick = { onIntent(ReservationsContract.Intent.SubmitNewReservation) },
            enabled = isCreateButtonEnabled,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@DefaultPreview
@Composable
private fun NewReservationSheetVisitorPreview() {
    Column(modifier = Modifier.background(BaseTheme.palette.neutral100)) {
        NewReservationSheetContent(
            locationName = "48 Rustaveli Avenue",
            form = ReservationsContract.NewReservationForm(
                customerType = CustomerType.VISITOR,
                guestCount = 10,
                selectedSlot = TimeSlotModel("ts1", "12:15 p.m.", "1:45 p.m."),
                selectedTable = TableModel("t1", 1, 4),
            ),
            onIntent = {},
            customerSuggestions = emptyList(),
            fromTimeSlots = listOf(
                TimeSlotModel("ts1", "12:00 p.m.", "1:30 p.m."),
                TimeSlotModel("ts2", "12:15 p.m.", "1:45 p.m."),
                TimeSlotModel("ts3", "12:30 p.m.", "2:00 p.m."),
            ),
            tables = listOf(
                TableModel("t1", 1, 4),
                TableModel("t2", 2, 2),
                TableModel("t3", 3, 6),
            ),
            isCreateButtonEnabled = true,
        )
    }
}

@DefaultPreview
@Composable
private fun NewReservationSheetExistingCustomerPreview() {
    Column(modifier = Modifier.background(BaseTheme.palette.neutral100)) {
        NewReservationSheetContent(
            locationName = "48 Rustaveli Avenue",
            form = ReservationsContract.NewReservationForm(
                customerType = CustomerType.EXISTING_CUSTOMER,
                customerName = "Jonson",
                guestCount = 10,
                selectedSlot = TimeSlotModel("ts2", "12:15 p.m.", "1:45 p.m."),
                selectedTable = TableModel("t1", 1, 4),
                customerSearchResults = emptyList(),
            ),
            onIntent = {},
            customerSuggestions = listOf(
                CustomerModel("1", "Jonson", "Doe", ""),
                CustomerModel("2", "Jonson", "Morar", ""),
                CustomerModel("3", "Jonson", "Douglas", ""),
            ),
            fromTimeSlots = listOf(
                TimeSlotModel("ts1", "12:00 p.m.", "1:30 p.m."),
                TimeSlotModel("ts2", "12:15 p.m.", "1:45 p.m."),
                TimeSlotModel("ts3", "12:30 p.m.", "2:00 p.m."),
            ),
            tables = listOf(
                TableModel("t1", 1, 4),
                TableModel("t2", 2, 2),
            ),
            isCreateButtonEnabled = true,
        )
    }
}
