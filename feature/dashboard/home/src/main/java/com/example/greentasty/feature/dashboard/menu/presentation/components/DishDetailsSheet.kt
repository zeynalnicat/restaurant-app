package com.example.greentasty.feature.dashboard.menu.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import coil3.compose.AsyncImage
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.menu.domain.model.DishDetailsModel
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.greentasty.core.common.util.toCleanString
import com.example.greentasty.uikit.components.base.BaseButton


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DishDetailsSheet(
    dish: DishDetailsModel,
    sheetState: SheetState,
    onDismiss: () -> Unit,
    preOrder: ((String) -> Unit)? = null
) {

    BaseBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BaseTheme.dimens.dp16),

            ) {
            AsyncImage(
                model = dish.imageUri,
                contentDescription = "",
                modifier = Modifier
                    .size(BaseTheme.dimens.dish_detail_img_size)
                    .align(Alignment.CenterHorizontally)
            )

            BaseText(
                text = dish.name,
                style = BaseTheme.style.s16Medium,
            )

            Spacer(BaseTheme.dimens.dp16)

            BaseText(
                text = dish.ingredients,
            )

            Spacer(BaseTheme.dimens.dp12)

            NutritionItem(
                label = stringResource(Strings.menu_calories),
                value = stringResource(Strings.menu_calories_value, dish.calories.toCleanString())
            )

            Spacer(BaseTheme.dimens.dp12)

            NutritionItem(
                label = stringResource(Strings.menu_protein),
                value = stringResource(Strings.menu_gram_value, dish.protein.toCleanString())
            )

            NutritionItem(
                label = stringResource(Strings.menu_fat),
                value = stringResource(Strings.menu_gram_value, dish.fat.toCleanString())
            )

            NutritionItem(
                label = stringResource(Strings.menu_carbs),
                value = stringResource(Strings.menu_gram_value, dish.carbs.toCleanString())
            )


            Spacer(BaseTheme.dimens.dp12)

            NutritionItem(
                label = stringResource(Strings.menu_vitamins),
                value = dish.ingredients
            )

            Spacer(BaseTheme.dimens.dp16)

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                BaseText(
                    style = BaseTheme.style.s16Medium,
                    text = stringResource(Strings.common_price, dish.price.toCleanString())
                )

                BaseText(
                    style = BaseTheme.style.s16Medium,
                    text = stringResource(Strings.menu_gram_value, dish.quantity.toCleanString())
                )
            }

            Spacer(BaseTheme.dimens.dp16)

            preOrder?.let {
                BaseButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(Strings.common_pre_order),
                    onClick = {
                        preOrder(dish.id)
                    }
                )
            }


        }


    }

}

@Composable
private fun NutritionItem(
    label: String,
    value: String
) {
    Row {
        BaseText(
            text = label,
            style = BaseTheme.style.s14Medium,
        )

        Spacer(BaseTheme.dimens.dp4)

        BaseText(
            text = value,
        )

    }
}