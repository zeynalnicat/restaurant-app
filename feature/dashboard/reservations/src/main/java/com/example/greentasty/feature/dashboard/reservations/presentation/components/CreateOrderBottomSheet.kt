package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateOrderBottomSheet(
    sheetState: SheetState,
    postIntent: (ReservationsContract.Intent) -> Unit,
    state: ReservationsContract.CreateOrderForm
) {

    val scrollState = rememberScrollState()
    var containerWidth by remember { mutableIntStateOf(0) }

    BaseBottomSheet(
        modifier = Modifier.verticalScroll(scrollState),
        sheetState = sheetState,
        onDismissRequest = {
            postIntent(ReservationsContract.Intent.DismissOrderSheet)
        }
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            BaseText(
                text = stringResource(Strings.reservation_create_order),
                style = BaseTheme.style.s16Medium
            )

            BaseIconButton(
                iconRes = Drawables.icon_cancel,
                color = BaseTheme.palette.neutral0,
                onClick = {
                    postIntent(ReservationsContract.Intent.DismissOrderSheet)
                }
            )
        }

        Spacer(BaseTheme.dimens.dp16)

        ReservationDetailsItem(
            text = stringResource(Strings.reservation_id_placeholder),
            value = "#" + state.reservationId
        )
        ReservationDetailsItem(
            text = stringResource(Strings.reservation_waiter_placeholder),
            value = state.waiterName
        )
        ReservationDetailsItem(
            text = stringResource(Strings.reservation_customer_placeholder),
            value = state.customerName
        )

        Spacer(BaseTheme.dimens.dp32)

        BaseText(
            text = stringResource(Strings.reservations_dishes),
            style = BaseTheme.style.s14Medium
        )

        BaseText(
            text = stringResource(Strings.reservation_dish_count, state.items.size),
        )

        state.items.forEach { dish ->
            key(dish.dishId) {
                OrderDishContainer(
                    dishModel = dish,
                    reservationId = state.reservationId,
                    postIntent = postIntent,
                    isLoading = false
                )
            }
        }

        BaseTextField(
            value = state.searchQuery,
            onValueChange = {
                postIntent(ReservationsContract.Intent.SearchDish(it))
            },
            label = stringResource(Strings.reservation_dishes_name),
            subLabel = stringResource(Strings.reservation_dishes_hint),
            placeholder = stringResource(Strings.reservation_dishes_placeholder),
            modifier = Modifier.onGloballyPositioned { containerWidth = it.size.width }

        )

        DropdownMenu(
            expanded = state.searchedDishes.isNotEmpty(),
            onDismissRequest = {
            },
            properties = PopupProperties(focusable = false),
            modifier = Modifier
                .width(with(LocalDensity.current) { containerWidth.toDp() - BaseTheme.dimens.dp24 })
                .heightIn(max = BaseTheme.dimens.dp48 * 3)
                .background(BaseTheme.palette.neutral0)
                .border(
                    BaseTheme.dimens.dp1,
                    BaseTheme.palette.neutral200,
                    RoundedCornerShape(BaseTheme.dimens.dp8),
                ),
            offset = DpOffset(x = BaseTheme.dimens.dp12, y = (-32).dp),

            ) {
            state.searchedDishes.forEachIndexed { index, dish ->
                key(dish.dishId) {
                    DropdownMenuItem(
                        text = {
                            BaseText(text = dish.name)
                        },
                        onClick = {
                            postIntent(ReservationsContract.Intent.DishSelected(dish))

                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (index == 0) BaseTheme.palette.green100 else Color.Transparent,
                            ),

                        )
                }
            }
        }

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            text = stringResource(Strings.reservation_create_order),
            onClick = {
                postIntent(ReservationsContract.Intent.CreateOrder)
            }
        )


    }
}


@Composable
private fun ReservationDetailsItem(
    text: String,
    value: String,
) {

    BaseText(
        text = buildAnnotatedString {
            withStyle(
                style = BaseTheme.style.s14Regular.toSpanStyle()
            ) {
                append(text)
            }



            withStyle(
                style = BaseTheme.style.s14Medium.toSpanStyle()
            ) {
                append(value)
            }
        }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@DefaultPreview
@Composable
private fun CreateOrderBottomSheetPreview() {
    val state = ReservationsContract.CreateOrderForm(
        reservationId = "123",
        waiterName = "John Doe",
        customerName = "Jane Doe",

        )

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    CreateOrderBottomSheet(
        sheetState = sheetState,
        postIntent = {},
        state = state
    )
}