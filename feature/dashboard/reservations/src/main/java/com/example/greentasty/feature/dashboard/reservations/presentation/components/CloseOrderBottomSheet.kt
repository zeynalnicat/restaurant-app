package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.greentasty.core.common.R
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CloseOrderBottomSheet(
    details: ReservationsContract.CloseOrderDetails,
    isLoading: Boolean,
    onCloseOrderRequested: () -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    BaseBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier
    ) {
        CloseOrderBottomSheetContent(
            details = details,
            isLoading = isLoading,
            onCloseOrderRequested = onCloseOrderRequested
        )
    }
}

@Composable
fun CloseOrderBottomSheetContent(
    details: ReservationsContract.CloseOrderDetails,
    isLoading: Boolean,
    onCloseOrderRequested: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = BaseTheme.dimens.dp24)
            .padding(bottom = BaseTheme.dimens.dp32),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.reservations_order_details_title),
            style = BaseTheme.style.s20SemiBold,
            modifier = Modifier.padding(vertical = BaseTheme.dimens.dp16)
        )

        HorizontalDivider(
            modifier = Modifier.padding(bottom = BaseTheme.dimens.dp16),
            thickness = BaseTheme.dimens.dp1,
            color = BaseTheme.palette.neutral200
        )

        OrderDetailsRow(
            label = stringResource(R.string.reservations_order_details_table),
            value = details.tableNumber
        )
        OrderDetailsRow(
            label = stringResource(R.string.reservations_order_details_customer),
            value = details.customerName
        )
        OrderDetailsRow(
            label = stringResource(R.string.reservations_order_details_guests),
            value = details.guestsCount.toString()
        )
        OrderDetailsRow(
            label = stringResource(R.string.reservations_order_details_date),
            value = details.timeSlot
        )

        HorizontalDivider(
            modifier = Modifier.padding(vertical = BaseTheme.dimens.dp16),
            thickness = BaseTheme.dimens.dp1,
            color = BaseTheme.palette.neutral200
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp8))

        CloseOrderSlider(
            isLoading = isLoading,
            onUnlockRequested = onCloseOrderRequested,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun OrderDetailsRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    isTotal: Boolean = false
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = BaseTheme.dimens.dp8),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = if (isTotal) BaseTheme.style.s16SemiBold else BaseTheme.style.s16Regular,
            color = if (isTotal) BaseTheme.palette.neutral950 else BaseTheme.palette.neutral600
        )
        Text(
            text = value,
            style = if (isTotal) BaseTheme.style.s16SemiBold else BaseTheme.style.s16Regular,
            color = BaseTheme.palette.neutral950
        )
    }
}

@DefaultPreview
@Composable
fun PreviewCloseOrderBottomSheet() {
    CloseOrderBottomSheet(
        details = ReservationsContract.CloseOrderDetails(
            tableNumber = "Table 1",
            customerName = "Zlatan Ibra",
            guestsCount = 4,
            timeSlot = "10:30 a.m. - 12:00 p.m."
        ),
        isLoading = false,
        onCloseOrderRequested = {},
        onDismissRequest = {}
    )
}
