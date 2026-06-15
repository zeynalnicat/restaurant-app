package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.shared.components.LocationContainer
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun TableResultCard(
    table: TableModel,
    onSlotClick: (TimeSlotModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    LocationContainer(
        location = LocationModel(
            id = table.tableId,
            address = table.locationAddress,
            name = "Table ${table.tableNumber}",
            description = "",
            totalCapacity = table.capacity,
            averageOccupancy = 0.0,
            rating = 0.0,
            imageUrl = "https://media.istockphoto.com/id/2149219718/photo/3d-render-of-cafe-restaurant-interior.jpg?s=612x612&w=0&k=20&c=IbJ_aLNJPLFkvPlDDEQIbcvR12gXx3nf8lthj4YDgVo=" // waiting for backend
        ),
        modifier = modifier.shadow(
            elevation = BaseTheme.dimens.dp2,
            shape = RoundedCornerShape(BaseTheme.dimens.dp16),
            ambientColor = Color.Gray.copy(alpha = 0.2f),
            spotColor = Color.Gray.copy(alpha = 0.2f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(BaseTheme.palette.neutral0)
                .padding(horizontal = BaseTheme.dimens.dp16),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = Drawables.icon_location),
                        contentDescription = null,
                        modifier = Modifier.size(BaseTheme.dimens.dp16),
                        tint = BaseTheme.palette.green200
                    )
                    BaseText(text = table.locationAddress)
                }

                BaseText(text = stringResource(Strings.reservation_modal_summary_table_prefix) + table.tableNumber)
            }

            Spacer(Modifier.height(BaseTheme.dimens.dp16))

            BaseText(text = stringResource(Strings.reservation_table_capacity, table.capacity))

            Spacer(Modifier.height(BaseTheme.dimens.dp16))

            BaseText(text = stringResource(Strings.reservation_slots_available, table.availableSlots.size, table.date))

            Spacer(Modifier.height(BaseTheme.dimens.dp12))

            TimeSlotList(slots = table.availableSlots, onSlotClick = onSlotClick)
        }
    }
}

@DefaultPreview
@Composable
private fun TableResultCardPreview() {
    TableResultCard(
        table = TableModel(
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
        onSlotClick = {}
    )
}
