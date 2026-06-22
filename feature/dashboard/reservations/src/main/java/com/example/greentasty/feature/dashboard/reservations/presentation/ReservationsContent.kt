package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.presentation.components.ReservationContainer
import com.example.greentasty.uikit.components.NoContentContainer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDatePicker
import com.example.greentasty.uikit.components.base.BaseFieldPlaceholder
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTimePicker
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReservationsContent(
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit,
    navigateBookTable: () -> Unit,
) {

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        postIntent(ReservationsContract.Intent.GetReservations)
    }

    if (showDatePicker) {
        BaseDatePicker(
            selectedDate = state.selectedDate,
            onDateSelected = { millis ->
                millis?.let {
                    postIntent(ReservationsContract.Intent.DateChanged(it))
                }
            },
            onDismiss = { showDatePicker = false }
        )
    }

    if (showTimePicker) {
        BaseTimePicker(
            selectedTime = state.selectedTime,
            times = state.availableTimeSlots,
            title = stringResource(Strings.reservation_select_time_title),
            subtitle = stringResource(Strings.reservation_time_interval_subtitle),
            onTimeSelected = { time ->
                postIntent(ReservationsContract.Intent.TimeChanged(time))
            },
            onDismiss = { showTimePicker = false }
        )
    }

    LazyColumn(
        contentPadding = PaddingValues(top = BaseTheme.dimens.dp16),
        modifier = Modifier
            .fillMaxSize()
            .padding(BaseTheme.dimens.dp16)

    ) {
        //Header
        item {
            Spacer(Modifier.height(BaseTheme.dimens.dp8))
            BaseText(
                text = stringResource(Strings.reservations_title),
                style = BaseTheme.style.s32Medium,
            )
        }

        // Waiter Greeting!
        item {
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF1F6425),
                                Color(0xFF2D7B32),
                                Color(0xFF338738)
                            )
                        ),
                        shape = RoundedCornerShape(BaseTheme.dimens.dp12)
                    )
                    .padding(BaseTheme.dimens.dp12),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp2),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "Hello, Alex Caper",
                        style = BaseTheme.style.s16SemiBold,
                        color = BaseTheme.palette.neutral0
                    )
                    Text(
                        text = "Waiter",
                        style = BaseTheme.style.s12Regular,
                        color = BaseTheme.palette.neutral100
                    )
                }
                Icon(
                    modifier = Modifier.size(BaseTheme.dimens.dp32),
                    imageVector = ImageVector.vectorResource(Drawables.logo),
                    tint = BaseTheme.palette.neutral200,
                    contentDescription = null
                )
            }
        }

        // Filters
        item {
            Spacer(Modifier.height(BaseTheme.dimens.dp16))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = BaseTheme.dimens.dp12,
                        shape = RoundedCornerShape(BaseTheme.dimens.dp16)
                    )
                    .background(
                        color = BaseTheme.palette.neutral0,
                        shape = RoundedCornerShape(BaseTheme.dimens.dp16)
                    )
                    .padding(BaseTheme.dimens.dp8)

            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
                ) {
                    BaseFieldPlaceholder(
                        label = state.selectedDate.ifEmpty { stringResource(Strings.reservation_select_date) },
                        icon = ImageVector.vectorResource(Drawables.icon_calendar),
                        onClick = { showDatePicker = true }
                    )

                    BaseFieldPlaceholder(
                        label = state.selectedTime.ifEmpty { stringResource(Strings.reservation_select_time) },
                        icon = ImageVector.vectorResource(Drawables.icon_clock),
                        onClick = { showTimePicker = true }
                    )

                    BaseFieldPlaceholder(
                        label = state.selectedTime.ifEmpty { "Select a table" },
                        icon = ImageVector.vectorResource(Drawables.icon_table),
                        onClick = { }
                    )

                    BaseButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Search",
                        onClick = {},
                    )
                }
            }
        }

        item {
            Spacer(Modifier.height(BaseTheme.dimens.dp16))
            val annotatedString = buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)) {
                    append("6 reservations ")
                }
                append(" Oct 12, 2024, 10:30 a.m ")
            }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = annotatedString,
                    style = BaseTheme.style.s12Regular
                )
                BaseButton(
                    text = "+  New",
                    height = BaseTheme.dimens.dp32,
                    contentPadding = PaddingValues(horizontal = BaseTheme.dimens.dp16),
                    shape = RoundedCornerShape(BaseTheme.dimens.dp24),
                    onClick = {},
                )
            }
        }

        if (
            state.reservations.isEmpty()
        ) {
            item {
                Box(
                    modifier = Modifier.fillParentMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    NoContentContainer(
                        title = stringResource(Strings.reservation_no_content),
                        description = stringResource(Strings.reservation_no_content_description),
                        iconRes = Drawables.icon_no_reservation,
                        action = navigateBookTable,
                        actionTitle = stringResource(Strings.book_table_title)

                    )
                }
            }

        } else {
            items(
                state.reservations.size,
                key = { index -> state.reservations[index].reservationId }) { index ->
                val reservation = state.reservations[index]

                ReservationContainer(
                    reservationsModel = reservation
                )

                Spacer(modifier = Modifier.height(BaseTheme.dimens.dp16))


            }
        }
    }
}


@DefaultPreview
@Composable
fun ReservationsContentPreview() {
    ReservationsContent(
        state = ReservationsContract.State(),
        postIntent = {}
    ) { }
}
