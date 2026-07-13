package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationManagementBar(
    modifier: Modifier = Modifier,
    showText: Boolean = true,
    reservationCount: Int,
    reservationDate: String,
    reservationTime: String,
) {
    if (!showText) return

    val reservationCountLabel = stringResource(Strings.reservation_count_label, reservationCount)
    val annotatedString = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)) {
            append("$reservationCountLabel ")
        }
        append(" for $reservationDate, $reservationTime ")
    }

    Text(
        modifier = modifier.fillMaxWidth(),
        text = annotatedString,
        style = BaseTheme.style.s12Regular,
        color = BaseTheme.palette.neutral400
    )
}

@DefaultPreview
@Composable
private fun ReservationManagementBarPreview() {
    ReservationManagementBar(
        showText = true,
        reservationCount = 5,
        reservationDate = "Dec 17, 2026",
        reservationTime = "12:00 p.m"
    )
}
