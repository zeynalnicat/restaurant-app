package com.example.greentasty.feature.dashboard.reservations.presentation.components

import android.annotation.SuppressLint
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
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
    modifier: Modifier = Modifier,
    locationName: String,
    customerType: CustomerType,
    onCustomerTypeChanged: (CustomerType) -> Unit,
    customerName: String,
    onCustomerNameChanged: (String) -> Unit,
    customerSuggestions: List<String>,
    onSuggestionSelected: (String) -> Unit,
    guestCount: Int,
    onGuestCountChanged: (Int) -> Unit,
    fromTimeSlots: List<TimeSlotModel>,
    selectedFromTime: TimeSlotModel?,
    onFromTimeSelected: (TimeSlotModel) -> Unit,
    selectedToTime: TimeSlotModel?,
    tables: List<TableModel>,
    selectedTable: TableModel?,
    onTableSelected: (TableModel) -> Unit,
    onMakeReservation: () -> Unit,
    onDismissRequest: () -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
) {
    BaseBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        containerColor = BaseTheme.palette.neutral100,
        modifier = modifier,
    ) {
        NewReservationSheetContent(
            locationName = locationName,
            customerType = customerType,
            onCustomerTypeChanged = onCustomerTypeChanged,
            customerName = customerName,
            onCustomerNameChanged = onCustomerNameChanged,
            customerSuggestions = customerSuggestions,
            onSuggestionSelected = onSuggestionSelected,
            guestCount = guestCount,
            onGuestCountChanged = onGuestCountChanged,
            fromTimeSlots = fromTimeSlots,
            selectedFromTime = selectedFromTime,
            onFromTimeSelected = onFromTimeSelected,
            selectedToTime = selectedToTime,
            tables = tables,
            selectedTable = selectedTable,
            onTableSelected = onTableSelected,
            onMakeReservation = onMakeReservation,
            onDismissRequest = onDismissRequest,
        )
    }
}

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
private fun NewReservationSheetContent(
    locationName: String,
    customerType: CustomerType,
    onCustomerTypeChanged: (CustomerType) -> Unit,
    customerName: String,
    onCustomerNameChanged: (String) -> Unit,
    customerSuggestions: List<String>,
    onSuggestionSelected: (String) -> Unit,
    guestCount: Int,
    onGuestCountChanged: (Int) -> Unit,
    fromTimeSlots: List<TimeSlotModel>,
    selectedFromTime: TimeSlotModel?,
    onFromTimeSelected: (TimeSlotModel) -> Unit,
    selectedToTime: TimeSlotModel?,
    tables: List<TableModel>,
    selectedTable: TableModel?,
    onTableSelected: (TableModel) -> Unit,
    onMakeReservation: () -> Unit,
    onDismissRequest: () -> Unit,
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
                onClick = onDismissRequest,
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

        // Customer type selection
        CustomerTypeOption(
            label = stringResource(Strings.new_reservation_visitor),
            selected = customerType == CustomerType.VISITOR,
            onClick = { onCustomerTypeChanged(CustomerType.VISITOR) },
        )

        CustomerTypeOption(
            label = stringResource(Strings.new_reservation_existing_customer),
            selected = customerType == CustomerType.EXISTING_CUSTOMER,
            onClick = { onCustomerTypeChanged(CustomerType.EXISTING_CUSTOMER) },
        )

        AnimatedVisibility(visible = customerType == CustomerType.EXISTING_CUSTOMER) {
            CustomerNameSection(
                value = customerName,
                onValueChange = onCustomerNameChanged,
                suggestions = customerSuggestions,
                onSuggestionSelected = onSuggestionSelected,
            )
        }

        // Guest picker
        GuestPicker(
            count = guestCount,
            onCountChanged = onGuestCountChanged,
        )

        // Time section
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
                selectedItem = selectedFromTime,
                onItemSelected = onFromTimeSelected,
                itemLabel = { it.from },
                label = stringResource(Strings.reservation_modal_from_label),
                placeholder = "--:--",
                leadingIcon = ImageVector.vectorResource(Drawables.icon_clock),
                modifier = Modifier.weight(1f),
            )
            BaseDropdown(
                items = emptyList(), // disabled field
                selectedItem = selectedToTime,
                onItemSelected = {  },
                itemLabel = { it.to },
                label = stringResource(Strings.reservation_modal_to_label),
                placeholder = "--:--",
                leadingIcon = ImageVector.vectorResource(Drawables.icon_clock),
                modifier = Modifier.weight(1f),
                enabled = false,
            )
        }

        // Table dropdown
        val context = LocalContext.current
        BaseDropdown(
            items = tables,
            selectedItem = selectedTable,
            onItemSelected = onTableSelected,
            itemLabel = { context.getString(Strings.reservation_table_filter_label, it.tableNumber) },
            placeholder = stringResource(Strings.new_reservation_select_table),
            modifier = Modifier.fillMaxWidth(),
        )

        // Make reservation button
        BaseButton(
            text = stringResource(Strings.reservation_modal_title),
            onClick = onMakeReservation,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@DefaultPreview
@Composable
private fun NewReservationSheetContentVisitorPreview() {
    Column(modifier = Modifier.background(BaseTheme.palette.neutral100)) {
        NewReservationSheetContent(
            locationName = "48 Rustaveli Avenue",
            customerType = CustomerType.VISITOR,
            onCustomerTypeChanged = {},
            customerName = "",
            onCustomerNameChanged = {},
            customerSuggestions = emptyList(),
            onSuggestionSelected = {},
            guestCount = 10,
            onGuestCountChanged = {},
            fromTimeSlots = listOf(TimeSlotModel("1", "12:00 p.m.", "1:30 p.m.")),
            selectedFromTime = TimeSlotModel("1", "12:00 p.m.", "1:30 p.m."),
            onFromTimeSelected = {},
            selectedToTime = TimeSlotModel("1", "12:00 p.m.", "1:30 p.m."),
            tables = emptyList(),
            selectedTable = null,
            onTableSelected = {},
            onMakeReservation = {},
            onDismissRequest = {},
        )
    }
}

@DefaultPreview
@Composable
private fun NewReservationSheetContentExistingCustomerPreview() {
    var customerName by remember { mutableStateOf("Jonson") }
    var guestCount by remember { mutableIntStateOf(10) }

    Column(modifier = Modifier.background(BaseTheme.palette.neutral100)) {
        NewReservationSheetContent(
            locationName = "48 Rustaveli Avenue",
            customerType = CustomerType.EXISTING_CUSTOMER,
            onCustomerTypeChanged = {},
            customerName = customerName,
            onCustomerNameChanged = { customerName = it },
            customerSuggestions = listOf("Jonson Doe", "Jonson Morar", "Jonson Douglas"),
            onSuggestionSelected = { customerName = it },
            guestCount = guestCount,
            onGuestCountChanged = { guestCount = it },
            fromTimeSlots = listOf(TimeSlotModel("1", "12:00 p.m.", "1:30 p.m.")),
            selectedFromTime = TimeSlotModel("1", "12:00 p.m.", "1:30 p.m."),
            onFromTimeSelected = {},
            selectedToTime = TimeSlotModel("1", "12:00 p.m.", "1:30 p.m."),
            onTableSelected = {},
            onMakeReservation = {},
            onDismissRequest = {},
            tables = emptyList(),
            selectedTable = null
        )
    }
}
