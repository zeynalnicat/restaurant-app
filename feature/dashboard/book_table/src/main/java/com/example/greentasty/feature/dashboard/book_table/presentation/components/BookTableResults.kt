package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun BookTableResults(
    tables: List<TableModel>,
    onSlotClick: (TableModel, TimeSlotModel) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = BaseTheme.palette.neutral100
            )
            .padding(vertical = BaseTheme.dimens.dp20)
    ) {
        BaseText(
            text = stringResource(Strings.reservation_tables_available, tables.size),
            style = BaseTheme.style.s14Regular,
            modifier = Modifier.padding(BaseTheme.dimens.dp16)
        )
        Spacer(Modifier.height(BaseTheme.dimens.dp16))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BaseTheme.dimens.dp16),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp16)
        ) {
            tables.forEach { table ->
                TableResultCard(
                    table = table,
                    onSlotClick = { slot -> onSlotClick(table, slot) }
                )
            }
        }
    }
}

@DefaultPreview
@Composable
private fun BookTableResultsPreview() {
    BookTableResults(
        tables = listOf(
            TableModel(
                tableId = "1",
                tableNumber = 1,
                capacity = 4,
                locationAddress = "43 Rustaveli Avenue",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/4/45/View_of_Tbilisi_from_Tabori_Church_2023-10-08-2.jpg",
                date = "Oct 14, 2024",
                availableSlots = listOf(
                    TimeSlotModel("1", "10:30 a.m.", "12:00 p.m."),
                    TimeSlotModel("2", "12:15 p.m.", "1:45 p.m."),
                    TimeSlotModel("3", "2:00 p.m.", "3:30 p.m."),
                    TimeSlotModel("4", "3:45 p.m.", "5:15 p.m."),
                    TimeSlotModel("5", "5:30 p.m.", "7:00 p.m.")
                )
            ),
            TableModel(
                tableId = "2",
                tableNumber = 2,
                capacity = 2,
                locationAddress = "43 Rustaveli Avenue",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/4/45/View_of_Tbilisi_from_Tabori_Church_2023-10-08-2.jpg",
                date = "Oct 14, 2024",
                availableSlots = listOf(
                    TimeSlotModel("1", "10:30 a.m.", "12:00 p.m."),
                    TimeSlotModel("2", "12:15 p.m.", "1:45 p.m.")
                )
            )
        ),
        onSlotClick = { _, _ -> }
    )
}
