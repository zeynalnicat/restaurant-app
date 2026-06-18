package com.example.greentasty.feature.dashboard.shared.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import coil3.compose.AsyncImage
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.greentasty.core.common.util.toCleanString


@Composable
fun DishContainer(
    dish: MenuDishModel,
    onClick: (String) -> Unit = {}
) {

    CardContainer(
        modifier = Modifier.clickable(
            onClick = {
                onClick(dish.id)
            }
        )
    ) {

        AsyncImage(
            model = dish.imageUrl,
            contentDescription = dish.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(BaseTheme.dimens.dish_image_height)

        )

        Spacer(BaseTheme.dimens.dp16)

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
                text = "${dish.price.toCleanString()} $",
                style = BaseTheme.style.s14Regular

            )

            Text(
                text = "${dish.weight.toCleanString()} g",
                style = BaseTheme.style.s14Regular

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
