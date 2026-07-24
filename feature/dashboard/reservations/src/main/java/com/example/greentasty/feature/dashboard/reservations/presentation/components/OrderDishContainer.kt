package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import coil3.compose.AsyncImage
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.util.toCleanString
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.modifier.shimmer
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun OrderDishContainer(
    dishModel: OrderDishModel,
    postIntent: (ReservationsContract.Intent) -> Unit,
    isLoading: Boolean = false,
) {

    CardContainer(
        modifier = Modifier
            .fillMaxWidth()
            .shimmer(isLoading)

    ) {

        if (isLoading) {
            Spacer(BaseTheme.dimens.dp60)
            return@CardContainer
        }

        Row(
            modifier = Modifier.fillMaxWidth()

        ) {

            if (dishModel.imageUrl.isEmpty()) {
                Image(
                    painter = painterResource(Drawables.no_image),
                    contentDescription = dishModel.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(BaseTheme.dimens.dp56)
                        .clip(
                            RoundedCornerShape(BaseTheme.dimens.dp16)
                        )

                )
            } else {
                AsyncImage(
                    model = dishModel.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(BaseTheme.dimens.dp56)
                        .clip(
                            RoundedCornerShape(BaseTheme.dimens.dp16)
                        )
                )
            }


            Spacer(BaseTheme.dimens.dp8)

            Column(
                verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
                modifier = Modifier.weight(1f)
            ) {
                BaseText(
                    maxLines = 1,
                    text = dishModel.name,
                    style = BaseTheme.style.s14Medium,
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BaseButton(
                        modifier = Modifier.height(BaseTheme.dimens.dp40),
                        text = "",
                        leadingIconRes = Drawables.icon_minus,
                        enabled = dishModel.quantity - 1 > 0,
                        style = ButtonStyle.Secondary,
                        onClick = {
                              postIntent(ReservationsContract.Intent.DishCountChanged(dishModel.dishId, -1))
                        }
                    )

                    BaseText(
                        text = dishModel.quantity.toString(),
                        style = BaseTheme.style.s14Medium,
                    )

                    BaseButton(
                        modifier = Modifier.height(BaseTheme.dimens.dp40),
                        text = "",
                        leadingIconRes = Drawables.icon_plus,
                        style = ButtonStyle.Secondary,
                        onClick = {
                            postIntent(ReservationsContract.Intent.DishCountChanged(dishModel.dishId, 1))
                        }
                    )
                }
            }

            Column(

                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {

                    BaseIconButton(
                        iconRes = Drawables.icon_delete,
                        color = BaseTheme.palette.neutral900,
                        onClick = {
                              postIntent(ReservationsContract.Intent.DishRemoved(dishModel))
                        }
                    )


                BaseText(
                    text = stringResource(Strings.common_price, dishModel.price.toCleanString()),
                    style = BaseTheme.style.s14Medium,
                )
            }
        }
    }
}