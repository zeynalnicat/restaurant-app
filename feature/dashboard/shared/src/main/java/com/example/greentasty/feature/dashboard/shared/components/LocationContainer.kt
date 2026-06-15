package com.example.greentasty.feature.dashboard.shared.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.modifier.applyIf
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun LocationContainer(
    location: LocationModel,
    navigateDetail: ((String) -> Unit)? = null
) {

    CardContainer(

        vertical = Arrangement.spacedBy(BaseTheme.dimens.dp8),
        modifier = Modifier.fillMaxWidth().applyIf(
            navigateDetail!=null
        ){
            clickable {
                navigateDetail?.invoke(location.id)
            }
        },
        contentPadding = PaddingValues(
            bottom = BaseTheme.dimens.dp16,
        )
    ) {

        AsyncImage(
            model = location.imageUrl,
            contentDescription = location.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(BaseTheme.dimens.dish_image_height)
                .clip(
                    RoundedCornerShape(
                        topStart = BaseTheme.dimens.dp16,
                        topEnd = BaseTheme.dimens.dp16
                    )
                )

        )

        Spacer(BaseTheme.dimens.dp16)



        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BaseTheme.dimens.dp16),
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)

        ) {
            Image(
                painter = painterResource(Drawables.icon_location),
                contentDescription = ""
            )

            BaseText(
                text = location.address,
                style = BaseTheme.style.s14Medium
            )
        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BaseTheme.dimens.dp16),
        ) {
            BaseText(
                style = BaseTheme.style.s14Medium,
                text = stringResource(Strings.home_total_capacity) + "   " + location.totalCapacity.toString() + " tables",
            )

            BaseText(
                style = BaseTheme.style.s14Medium,
                text = stringResource(Strings.home_average_occupancy) + "   " + location.averageOccupancy.toInt()
                    .toString() + "%",
            )

        }
    }


}


@DefaultPreview
@Composable
private fun LocationContainerPreview() {

    LocationContainer(
        location = LocationModel.mock
    )

}