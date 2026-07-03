package com.example.greentasty.uikit.components.base

import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseDatePicker(
    selectedDate: String,
    onDateSelected: (Long?) -> Unit,
    onDismiss: () -> Unit,
    selectableDates: SelectableDates = object : SelectableDates {}
) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = remember(selectedDate) {
            if (selectedDate.isEmpty()) null
            else SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .apply { timeZone = TimeZone.getTimeZone("UTC") }
                .parse(selectedDate)?.time
        },
        selectableDates = selectableDates
    )

    DatePickerDialog(
        colors = DatePickerDefaults.colors(
            containerColor = BaseTheme.palette.neutral100,
            titleContentColor = BaseTheme.palette.neutral900,
            headlineContentColor = BaseTheme.palette.neutral900,
            weekdayContentColor = BaseTheme.palette.neutral900,
            subheadContentColor = BaseTheme.palette.neutral900,
            yearContentColor = BaseTheme.palette.neutral900,
            selectedDayContainerColor = BaseTheme.palette.neutral100,
            dayInSelectionRangeContainerColor = BaseTheme.palette.neutral100,
            disabledSelectedDayContainerColor = BaseTheme.palette.neutral100,
            disabledSelectedYearContainerColor = BaseTheme.palette.neutral100,
            dayContentColor = BaseTheme.palette.neutral900,
        )
        ,
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                onDateSelected(datePickerState.selectedDateMillis)
                onDismiss()
            }) {
                Text(
                    text = stringResource(Strings.common_ok),
                    style = BaseTheme.style.s14Medium,
                    color = BaseTheme.palette.green200
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = stringResource(Strings.common_cancel),
                    style = BaseTheme.style.s14Medium,
                    color = BaseTheme.palette.neutral900
                )
            }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}

object DatePickerDefaults {
    @OptIn(ExperimentalMaterial3Api::class)
    val future30Days: SelectableDates
        get() = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                val calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }
                val startOfToday = calendar.timeInMillis
                calendar.add(Calendar.DAY_OF_YEAR, 30)
                val thirtyDaysFromNow = calendar.timeInMillis

                return utcTimeMillis in startOfToday..thirtyDaysFromNow
            }
        }
}
