package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ReservationManagementBar(
    modifier: Modifier = Modifier,
    reservationCount: Int,
    onNewReservationClick: () -> Unit
) {
    val reservationCountLabel = stringResource(Strings.reservation_count_label, reservationCount)
    val annotatedString = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)) {
            append("$reservationCountLabel ")
        }
        append(" Oct 12, 2024, 10:30 a.m ")  //mock
    }
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = annotatedString,
            style = BaseTheme.style.s12Regular
        )
        BaseButton(
            text = stringResource(Strings.reservation_new_button),
            height = BaseTheme.dimens.dp32,
            contentPadding = PaddingValues(horizontal = BaseTheme.dimens.dp16),
            shape = RoundedCornerShape(BaseTheme.dimens.dp24),
            onClick = onNewReservationClick,
        )
    }
}

@DefaultPreview
@Composable
private fun ReservationManagementBarPreview() {
    ReservationManagementBar(
        reservationCount = 5,
        onNewReservationClick = {}
    )
}
