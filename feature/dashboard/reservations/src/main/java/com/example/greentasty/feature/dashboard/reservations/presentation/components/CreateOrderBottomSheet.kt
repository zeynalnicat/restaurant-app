package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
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

    BaseBottomSheet(
        modifier = Modifier.verticalScroll(scrollState),
        sheetState = sheetState,
        onDismissRequest = {}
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
                iconRes = Drawables.icon_back,
                color = BaseTheme.palette.neutral0,
                onClick = { }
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
            key(dish.id) {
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
            onValueChange = {},
            label = stringResource(Strings.reservation_dishes_name),
            subLabel = stringResource(Strings.reservation_dishes_hint),
            placeholder = stringResource(Strings.reservation_dishes_placeholder),

            )

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            text = stringResource(Strings.reservation_create_order),
            onClick = { }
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
private fun CreateOrderBottomSheetPreview(){
    val state = ReservationsContract.CreateOrderForm(
        reservationId = "123",
        waiterName = "John Doe",
        customerName = "Jane Doe",

    )

    val sheetState = rememberModalBottomSheetState()

    CreateOrderBottomSheet(
        sheetState = sheetState,
        postIntent = {},
        state = state
    )
}