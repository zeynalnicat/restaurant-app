package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationSummary(
    locationAddress: String,
    tableNumber: Int,
    date: String,
    modifier: Modifier = Modifier
) {
    val annotatedString = buildAnnotatedString {
        append(stringResource(Strings.reservation_modal_summary_prefix))
        withStyle(style = SpanStyle(fontWeight = FontWeight.Medium)) {
            append(locationAddress)
        }
        append(", ")
        withStyle(style = SpanStyle(fontWeight = FontWeight.Medium)) {
            append(stringResource(Strings.reservation_modal_summary_table_prefix))
            append(tableNumber.toString())
        }
        append(stringResource(Strings.reservation_modal_summary_date_prefix))
        withStyle(style = SpanStyle(fontWeight = FontWeight.Medium)) {
            append(date)
        }
    }

    BaseText(
        text = annotatedString,
        style = BaseTheme.style.s14Regular,
        color = BaseTheme.palette.neutral900,
        modifier = modifier
    )
}

@DefaultPreview
@Composable
fun ReservationSummaryPreview() {
    ReservationSummary(
        locationAddress = "48 Rustaveli Avenue",
        tableNumber = 1,
        date = "March 14, 2026"
    )
}
