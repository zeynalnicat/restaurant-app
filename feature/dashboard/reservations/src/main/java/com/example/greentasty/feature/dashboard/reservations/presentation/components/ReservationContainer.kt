package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationActions
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationsModel
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun ReservationContainer(
    reservationsModel: ReservationsModel
) {
    var isExpanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(BaseTheme.dimens.dp24))
            .background(BaseTheme.palette.neutral0)
            .clickable { isExpanded = !isExpanded }
            .border(
                width = BaseTheme.dimens.dp1,
                color = BaseTheme.palette.neutral100,
                shape = RoundedCornerShape(BaseTheme.dimens.dp24)
            )
    ) {
        Column {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BaseTheme.palette.green100)
                    .padding(BaseTheme.dimens.dp16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12)
                ) {
                    Box(
                        modifier = Modifier
                            .size(BaseTheme.dimens.dp32)
                            .clip(CircleShape)
                            .background(Color(0xFF33691E)),
                        contentAlignment = Alignment.Center
                    ) {
                        BaseText(
                            text = "T" + reservationsModel.tableNumber,
                            color = BaseTheme.palette.neutral0,
                            style = BaseTheme.style.s12Regular.copy(fontWeight = FontWeight.Bold)
                        )
                    }

                    BaseText(
                        text = "Table " + reservationsModel.tableNumber,
                        style = BaseTheme.style.s16SemiBold,
                        color = Color(0xFF33691E)
                    )
                }

                StatusContainer(reservationsModel.status)
            }

            HorizontalDivider(color = BaseTheme.palette.neutral100)

            // Body
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(BaseTheme.dimens.dp16)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
                        ) {
                            Icon(
                                painter = painterResource(Drawables.icon_location),
                                contentDescription = null,
                                tint = BaseTheme.palette.green200,
                                modifier = Modifier.size(BaseTheme.dimens.dp16)
                            )
                            BaseText(
                                text = reservationsModel.locationName,
                                style = BaseTheme.style.s14Regular,
                                color = BaseTheme.palette.neutral600
                            )
                        }

                        Spacer(BaseTheme.dimens.dp8)

                        BaseText(
                            text = "Reserved Table", // Generic title... still questions about user role and so
                            style = BaseTheme.style.s20Medium.copy(fontWeight = FontWeight.Bold),
                            color = BaseTheme.palette.neutral900
                        )

                        Spacer(BaseTheme.dimens.dp8)

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
                            ) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(Drawables.icon_calendar),
                                    contentDescription = null,
                                    tint = BaseTheme.palette.neutral400,
                                    modifier = Modifier.size(BaseTheme.dimens.dp16)
                                )
                                BaseText(
                                    text = reservationsModel.date,
                                    style = BaseTheme.style.s12Regular,
                                    color = BaseTheme.palette.neutral400
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
                            ) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(Drawables.icon_clock),
                                    contentDescription = null,
                                    tint = BaseTheme.palette.neutral400,
                                    modifier = Modifier.size(BaseTheme.dimens.dp16)
                                )
                                BaseText(
                                    text = reservationsModel.timeFrom + " - " + reservationsModel.timeTo,
                                    style = BaseTheme.style.s12Regular,
                                    color = BaseTheme.palette.neutral400
                                )
                            }
                        }
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        // Guest Badge
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(BaseTheme.dimens.dp16))
                                .background(BaseTheme.palette.green100)
                                .padding(
                                    horizontal = BaseTheme.dimens.dp12,
                                    vertical = BaseTheme.dimens.dp4
                                ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
                        ) {
                            Icon(
                                painter = painterResource(Drawables.icon_people),
                                contentDescription = null,
                                tint = Color(0xFF33691E),
                                modifier = Modifier.size(BaseTheme.dimens.dp16)
                            )
                            BaseText(
                                text = reservationsModel.guests.toString(),
                                style = BaseTheme.style.s14SemiBold,
                                color = Color(0xFF33691E)
                            )
                        }

                        Spacer(BaseTheme.dimens.dp8)

                        Icon(
                            painter = painterResource(if (isExpanded) Drawables.icon_arrow_up else Drawables.icon_arrow_down),
                            contentDescription = null,
                            tint = BaseTheme.palette.neutral200,
                            modifier = Modifier.size(BaseTheme.dimens.dp16)
                        )
                    }
                }

                // Expanded Actions
                AnimatedVisibility(visible = isExpanded) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = BaseTheme.dimens.dp16),
                        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
                    ) {
                        reservationsModel.availableActions.forEach { action ->
                            BaseButton(
                                style = if (action == ReservationActions.CANCEL) ButtonStyle.Primary else ButtonStyle.Secondary,
                                modifier = Modifier.fillMaxWidth(),
                                height = BaseTheme.dimens.dp16,
                                text = action.title,
                                onClick = {  }
                            )
                        }
                    }
                }
            }
        }
    }
}


@DefaultPreview
@Composable
private fun ReservationContainerPreview() {
    ReservationContainer(
        reservationsModel = ReservationsModel.mock
    )
}
