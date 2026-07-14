package com.example.greentasty.feature.dashboard.cart.presentation.components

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
import com.example.greentasty.feature.dashboard.cart.domain.model.CartDishModel
import com.example.greentasty.feature.dashboard.cart.presentation.CartContract
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.modifier.shimmer
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun NotSubmittedDishContainer(
    cartDishModel: CartDishModel,
    reservationId: String,
    postIntent: (CartContract.Intent) -> Unit,
    isDraftOrder: Boolean = true,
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

            if (cartDishModel.imageUrl.isEmpty()) {
                Image(
                    painter = painterResource(Drawables.no_image),
                    contentDescription = cartDishModel.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(BaseTheme.dimens.dp56)
                        .clip(
                            RoundedCornerShape(BaseTheme.dimens.dp16)
                        )

                )
            } else {
                AsyncImage(
                    model = cartDishModel.imageUrl,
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
                    text = cartDishModel.name,
                    style = BaseTheme.style.s14Medium,
                )

                BaseText(
                    text = stringResource(
                        Strings.cart_expected_time,
                        cartDishModel.expectedReadyTime
                    ),
                    style = BaseTheme.style.s12Regular,
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BaseButton(
                        modifier = Modifier.height(BaseTheme.dimens.dp40),
                        text = "",
                        leadingIconRes = Drawables.icon_minus,
                        enabled = cartDishModel.quantity - 1 > 0,
                        style = ButtonStyle.Secondary,
                        onClick = {
                            if (!isDraftOrder) {
                                postIntent(
                                    CartContract.Intent.ModifyQuantity(
                                        reservationId,
                                        cartDishModel.dishId,
                                        -1
                                    )
                                )
                            } else {
                                postIntent(
                                    CartContract.Intent.DecrementQuantity(
                                        reservationId,
                                        cartDishModel.id
                                    )
                                )
                            }
                        }
                    )

                    BaseText(
                        text = cartDishModel.quantity.toString(),
                        style = BaseTheme.style.s14Medium,
                    )

                    BaseButton(
                        modifier = Modifier.height(BaseTheme.dimens.dp40),
                        text = "",
                        leadingIconRes = Drawables.icon_plus,
                        style = ButtonStyle.Secondary,
                        onClick = {
                            if (!isDraftOrder) {
                                postIntent(
                                    CartContract.Intent.ModifyQuantity(
                                        reservationId,
                                        cartDishModel.dishId,
                                        1
                                    )
                                )
                            } else {
                                postIntent(
                                    CartContract.Intent.IncrementQuantity(
                                        reservationId,
                                        cartDishModel.id
                                    )
                                )
                            }

                        }
                    )
                }
            }

            Column(

                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {

                if (isDraftOrder) {
                    BaseIconButton(
                        iconRes = Drawables.icon_delete,
                        color = BaseTheme.palette.neutral900,
                        onClick = {
                            postIntent(
                                CartContract.Intent.DeleteDish(
                                    reservationId,
                                    cartDishModel.id
                                )
                            )
                        }
                    )
                }

                BaseText(
                    text = stringResource(Strings.common_price, cartDishModel.price.toCleanString()),
                    style = BaseTheme.style.s14Medium,
                )
            }
        }
    }
}

@DefaultPreview
@Composable
private fun OrderDishContainerPreview() {
    NotSubmittedDishContainer(
        cartDishModel = CartDishModel.mock,
        postIntent = {},
        reservationId = ""
    )
}

