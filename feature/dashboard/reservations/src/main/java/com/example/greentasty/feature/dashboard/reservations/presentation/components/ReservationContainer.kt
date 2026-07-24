package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationActions
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.feature.dashboard.reservations.presentation.model.ReservationCardUiModel
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.ConfirmationDialog
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.modifier.shimmer
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun ReservationContainer(
    model: ReservationCardUiModel,
    postIntent: (ReservationsContract.Intent) -> Unit,
    navigateMenu: (String, String) -> Unit,
    navigateCart: (String) -> Unit,
    isLoading: Boolean = false,
) {
    var isExpanded by remember { mutableStateOf(false) }

    var showCancelDialog by remember { mutableStateOf(false) }

    AnimatedVisibility(
        visible = showCancelDialog
    ) {
        ConfirmationDialog(
            onDismiss = {
                showCancelDialog = false
            },
            onConfirm = {
                postIntent(ReservationsContract.Intent.CancelReservation(model.reservationId))
                showCancelDialog = false
            },
            confirmationText = stringResource(Strings.reservation_confirm_cancel),
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()

            .shadow(
                elevation = BaseTheme.dimens.dp8,
                shape = RoundedCornerShape(BaseTheme.dimens.dp24)
            )
            .background(
                color = BaseTheme.palette.neutral0,
                shape = RoundedCornerShape(BaseTheme.dimens.dp24)
            )
            .clickable { isExpanded = !isExpanded }
            .border(
                width = BaseTheme.dimens.dp1,
                color = BaseTheme.palette.neutral100,
                shape = RoundedCornerShape(BaseTheme.dimens.dp24)
            )
            .shimmer(isLoading)
    ) {

        if (isLoading) {
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(BaseTheme.dimens.dp130))
            return@Box
        }
        Column {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BaseTheme.palette.green100.copy(alpha = 0.7f))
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
                            .background(BaseTheme.palette.green500),
                        contentAlignment = Alignment.Center
                    ) {
                        BaseText(
                            text = "T" + model.tableNumber,
                            color = BaseTheme.palette.neutral0,
                            style = BaseTheme.style.s12Regular.copy(fontWeight = FontWeight.Bold)
                        )
                    }

                    BaseText(
                        text = "Table " + model.tableNumber,
                        style = BaseTheme.style.s16SemiBold,
                        color = BaseTheme.palette.green500
                    )
                }

                StatusContainer(model.status)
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
                                text = model.locationName,
                                style = BaseTheme.style.s14Regular,
                                color = BaseTheme.palette.neutral600
                            )
                        }

                        Spacer(BaseTheme.dimens.dp8)

                        if (model.guestTypeLabel != null) {
                            BaseText(
                                text = model.guestTypeLabel,
                                style = BaseTheme.style.s12Regular.copy(
                                    fontStyle = FontStyle.Italic
                                ),
                                color = BaseTheme.palette.neutral600
                            )
                        }

                        if (model.displayName != null) {
                            BaseText(
                                text = model.displayName,
                                style = BaseTheme.style.s20Medium.copy(fontWeight = FontWeight.Bold),
                                color = BaseTheme.palette.neutral900
                            )
                        }

                        if (model.hasPreOrders) {
                            Spacer(BaseTheme.dimens.dp4)
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
                            ) {
                                Icon(
                                    painter = painterResource(Drawables.icon_dish),
                                    contentDescription = null,
                                    tint = BaseTheme.palette.green500
                                )
                                BaseText(
                                    text = "Pre-order: ${model.preOrdersCount} dishes",
                                    style = BaseTheme.style.s14Regular,
                                    color = BaseTheme.palette.green500
                                )
                            }
                        }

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
                                    text = model.displayDate,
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
                                    text = model.timeFrom + " - " + model.timeTo,
                                    style = BaseTheme.style.s12Regular,
                                    color = BaseTheme.palette.neutral400
                                )
                            }
                        }
                    }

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
                            tint = BaseTheme.palette.green500,
                            modifier = Modifier.size(BaseTheme.dimens.dp16)
                        )
                        BaseText(
                            text = model.guests.toString(),
                            style = BaseTheme.style.s14SemiBold,
                            color = BaseTheme.palette.green500
                        )
                    }
                }
            }

            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(BaseTheme.dimens.dp16),
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
                verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
                maxItemsInEachRow = 2
            ) {
                model.availableActions.forEach { action ->
                    val style = when (action) {
                        ReservationActions.CANCEL -> ButtonStyle.Tertiary
                        ReservationActions.EDIT,
                        ReservationActions.LEAVE_FEEDBACK,
                        ReservationActions.ANONYMOUS_FEEDBACK,
                        ReservationActions.UPDATE_FEEDBACK -> ButtonStyle.Secondary

                        else -> ButtonStyle.Primary
                    }

                    val onClick: () -> Unit = when (action) {
                        ReservationActions.CANCEL -> {
                            {
                                showCancelDialog = true
                            }
                        }

                        ReservationActions.EDIT -> {
                            {
                                postIntent(ReservationsContract.Intent.EditReservation(model))
                            }
                        }

                        ReservationActions.LEAVE_FEEDBACK -> {
                            {
                                postIntent(ReservationsContract.Intent.ReservationSelected(model.reservationId))
                            }
                        }

                        ReservationActions.UPDATE_FEEDBACK -> {
                            {
                                postIntent(ReservationsContract.Intent.GetReservationFeedback(model.reservationId))
                            }
                        }

                        ReservationActions.PRE_ORDER -> {
                            {
                                navigateMenu(
                                    model.locationId ?: "",
                                    model.reservationId,

                                    )
                            }
                        }

                        ReservationActions.EDIT_PRE_ORDER -> {
                            {
                                navigateCart(model.reservationId)
                            }
                        }

                        ReservationActions.EDIT_ORDER -> {
                            {
                                postIntent(
                                    ReservationsContract.Intent.GetOrderDetail(model.reservationId,model.locationId ?: "")
                                )
                            }
                        }

                        ReservationActions.CREATE_ORDER -> {
                            {
                                postIntent(
                                    ReservationsContract.Intent.OpenOrderReservationSheet(
                                        model
                                    )
                                )
                            }
                        }

                        ReservationActions.ANONYMOUS_FEEDBACK -> {
                            {
                                postIntent(ReservationsContract.Intent.CloseOrder(model.reservationId))
                            }
                        }
                    }

                    BaseButton(
                        modifier = Modifier.weight(1f),
                        text = stringResource(action.title),
                        style = style,
                        height = BaseTheme.dimens.dp40,
                        shape = RoundedCornerShape(BaseTheme.dimens.dp16),
                        onClick = onClick
                    )

                }
            }

        }
    }
}


@DefaultPreview
@Composable
private fun ReservationContainerPreview() {
    ReservationContainer(
        model = ReservationCardUiModel.mock,
        navigateMenu = { _, _ -> },
        postIntent = {},
        navigateCart = { }
    )
}
