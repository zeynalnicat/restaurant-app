package com.example.greentasty.feature.dashboard.menu.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import coil3.compose.AsyncImage
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.util.toCleanString
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DishDetailsSheet(
    dish: DishDetailsModel,
    sheetState: SheetState,
    onDismiss: () -> Unit,
    preOrder: ((String) -> Unit)? = null
) {


    val scope = rememberCoroutineScope()


    BaseBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BaseTheme.dimens.dp16),

            ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {

                BaseIconButton(
                    color = BaseTheme.palette.neutral900,
                    iconRes = Drawables.icon_cancel
                ) {
                    scope.launch {
                        sheetState.hide()
                        onDismiss()
                    }
                }
            }

            if(dish.imageUrl.isEmpty()){
                Image(
                    painter = painterResource(Drawables.no_image),
                    contentDescription = "",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(BaseTheme.dimens.dish_detail_img_size)
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(BaseTheme.dimens.dp16))
                )
            }else{
                AsyncImage(
                    model = dish.imageUrl,
                    contentDescription = "",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(BaseTheme.dimens.dish_detail_img_size)
                        .clip(RoundedCornerShape(BaseTheme.dimens.dp16))
                        .align(Alignment.CenterHorizontally)
                )
            }

            Spacer(BaseTheme.dimens.dp16)


            BaseText(
                text = dish.name,
                style = BaseTheme.style.s16Medium,
            )

            Spacer(BaseTheme.dimens.dp16)

            BaseText(
                text = dish.ingredients.joinToString(" "),
            )

            Spacer(BaseTheme.dimens.dp12)

            NutritionItem(
                label = stringResource(Strings.menu_calories),
                value = dish.nutritionalFacts.calories
            )

            Spacer(BaseTheme.dimens.dp12)

            NutritionItem(
                label = stringResource(Strings.menu_protein),
                value = dish.nutritionalFacts.protein
            )

            NutritionItem(
                label = stringResource(Strings.menu_fat),
                value = dish.nutritionalFacts.fat
            )

            NutritionItem(
                label = stringResource(Strings.menu_carbs),
                value = dish.nutritionalFacts.carbs
            )


            Spacer(BaseTheme.dimens.dp12)

            NutritionItem(
                label = stringResource(Strings.menu_vitamins),
                value = dish.nutritionalFacts.vitamins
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
                    text = stringResource(Strings.menu_gram_value, dish.weight.toCleanString())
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
    BaseText(
        text = buildAnnotatedString {
            withStyle(SpanStyle(fontWeight = FontWeight.Medium)) {
                append(label)
            }
            append(" ")
            append(value)
        },
    )
}