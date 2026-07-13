package com.example.greentasty.feature.dashboard.shared.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import coil3.compose.AsyncImage
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.util.toCleanString
import com.example.greentasty.feature.dashboard.shared.domain.DishState
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.modifier.applyIf
import com.example.greentasty.uikit.foundation.modifier.shimmer
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun DishContainer(
    dish: MenuDishModel,
    isLoading: Boolean = false,
    onClick: (String) -> Unit = {},
    preOrder: (() -> Unit)? = null
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        CardContainer(
            modifier = Modifier
                .shimmer(isLoading)
                .applyIf(
                    dish.state == DishState.ON_STOP && !isLoading,
                ) {
                    alpha(0.5f)
                }
                .clickable(
                    enabled = !isLoading,
                    onClick = {
                        onClick(dish.id)
                    }
                )
        ) {

            if (isLoading) {
                Spacer(BaseTheme.dimens.dish_image_height + BaseTheme.dimens.dp60)
                return@CardContainer
            }

            if (dish.imageUrl.isEmpty()) {
                Image(
                    painter = painterResource(Drawables.no_image),
                    contentDescription = dish.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(BaseTheme.dimens.dish_image_height)
                        .clip(RoundedCornerShape(BaseTheme.dimens.dp16))

                )
            } else {
                AsyncImage(
                    model = dish.imageUrl,
                    contentDescription = dish.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(BaseTheme.dimens.dish_image_height)
                        .clip(RoundedCornerShape(BaseTheme.dimens.dp16))

                )
            }


            Spacer(BaseTheme.dimens.dp8)


            Spacer(BaseTheme.dimens.dp8)


            Text(
                text = dish.name,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style = BaseTheme.style.s14Medium
            )

            Spacer(BaseTheme.dimens.dp4)



            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(

                    text = stringResource(Strings.common_price,dish.price.toCleanString()),
                    style = BaseTheme.style.s14Regular

                )

                Text(
                    text = "${dish.weight.toCleanString()} g",
                    style = BaseTheme.style.s14Regular

                )


            }

            Spacer(BaseTheme.dimens.dp16)

            preOrder?.let {
                BaseButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(Strings.common_pre_order),
                    onClick = {
                        preOrder()
                    }
                )
            }


        }

        if (dish.quantity > 0) {

            Box(
                modifier = Modifier
                    .padding(BaseTheme.dimens.dp16)
                    .align(Alignment.TopStart)
                    .border(
                        BaseTheme.dimens.dp2,
                        BaseTheme.palette.badgeBorder,
                        RoundedCornerShape(BaseTheme.dimens.dp8)
                    )
                    .background(BaseTheme.palette.badgeColor, RoundedCornerShape(BaseTheme.dimens.dp8))
                    .clip(RoundedCornerShape(BaseTheme.dimens.dp8))
                    .padding(horizontal = BaseTheme.dimens.dp10, vertical = BaseTheme.dimens.dp4)
            ) {
                BaseText(
                    text = dish.quantity.toString(),
                    color = BaseTheme.palette.badgeText,
                    style = BaseTheme.style.s16SemiBold,
                    modifier = Modifier.align(Alignment.Center)
                )
            }


        }

        if (dish.state == DishState.ON_STOP) {
            DishStatusContainer(
                status = dish.state,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(BaseTheme.dimens.dp16)
            )
        }
    }


}


@DefaultPreview
@Composable
fun DishContainerPreview() {
    DishContainer(
        dish = MenuDishModel.mock
    )

}
