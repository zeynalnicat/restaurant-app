package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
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
    state: ReservationsContract.OrderForm
) {

    val scrollState = rememberScrollState()
    var fieldHeightPx by remember { mutableIntStateOf(0) }
    val density = LocalDensity.current
    var containerWidth by remember { mutableIntStateOf(0) }
    val focusManager = LocalFocusManager.current

    BaseBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {
            postIntent(ReservationsContract.Intent.DismissOrderSheet)
        }
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(horizontal = BaseTheme.dimens.dp16)
                .padding(bottom = BaseTheme.dimens.dp24),
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                BaseText(
                    text = stringResource(if (!state.isEditAction) Strings.reservation_create_order else Strings.reservation_update_order),
                    style = BaseTheme.style.s16SemiBold
                )

                BaseIconButton(
                    iconRes = Drawables.icon_cancel,
                    color = BaseTheme.palette.neutral900,
                    onClick = {
                        postIntent(ReservationsContract.Intent.DismissOrderSheet)
                    }
                )
            }


            ReservationDetailsItem(
                text = stringResource(Strings.reservation_id_placeholder),
                value = "#" + state.reservationId
            )
            ReservationDetailsItem(
                text = stringResource(Strings.reservation_waiter_placeholder),
                value = state.waiterName
            )

            state.customerName.ifEmpty { null }?.let {
                ReservationDetailsItem(
                    text = stringResource(Strings.reservation_customer_placeholder),
                    value = it
                )
            }


            Spacer(BaseTheme.dimens.dp32)

            BaseText(
                text = stringResource(Strings.reservations_dishes),
                style = BaseTheme.style.s14SemiBold
            )

            BaseText(
                text = stringResource(Strings.reservation_dish_count, state.items.size),
            )

            Spacer(BaseTheme.dimens.dp16)


            state.items.forEach { dish ->
                key(dish.dishId) {
                    OrderDishContainer(
                        dishModel = dish,
                        postIntent = postIntent,
                        isLoading = false
                    )
                }
            }

            Spacer(BaseTheme.dimens.dp16)


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .onGloballyPositioned { containerWidth = it.size.width }
            ) {
                BaseTextField(
                    value = state.searchQuery,
                    onValueChange = {
                        postIntent(ReservationsContract.Intent.SearchDish(it))
                    },
                    label = stringResource(Strings.reservation_dishes_name),
                    subLabel = stringResource(Strings.reservation_dishes_hint),
                    placeholder = stringResource(Strings.reservation_dishes_placeholder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .onGloballyPositioned { fieldHeightPx = it.size.height }
                )

                DropdownMenu(
                    expanded = state.searchedDishes.isNotEmpty(),
                    onDismissRequest = {},
                    properties = PopupProperties(focusable = false),
                    modifier = Modifier
                        .width(with(density) { containerWidth.toDp() - BaseTheme.dimens.dp16 })
                        .background(BaseTheme.palette.neutral0)
                        .border(
                            BaseTheme.dimens.dp1,
                            BaseTheme.palette.neutral200,
                            RoundedCornerShape(BaseTheme.dimens.dp8),
                        )
                ) {
                    state.searchedDishes.forEachIndexed { index, dish ->
                        key(dish.dishId) {
                            DropdownMenuItem(
                                text = { BaseText(text = dish.name) },
                                onClick = {
                                    postIntent(ReservationsContract.Intent.DishSelected(dish))
                                    focusManager.clearFocus()
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (index == 0) BaseTheme.palette.green100 else Color.Transparent)
                            )
                        }
                    }
                }
            }

            Spacer(BaseTheme.dimens.dp16)

            BaseButton(
                text = stringResource(if (!state.isEditAction) Strings.reservation_create_order else Strings.reservation_update_order),
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (!state.isEditAction) {
                        postIntent(ReservationsContract.Intent.CreateOrder)
                    }else{
                        postIntent(ReservationsContract.Intent.UpdateOrder)
                    }

                }
            )


        }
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

            append("  ")


            withStyle(
                style = BaseTheme.style.s14SemiBold.toSpanStyle()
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
    val state = ReservationsContract.OrderForm(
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