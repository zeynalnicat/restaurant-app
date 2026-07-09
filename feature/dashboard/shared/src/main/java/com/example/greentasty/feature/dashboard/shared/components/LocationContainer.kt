package com.example.greentasty.feature.dashboard.shared.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.modifier.applyIf
import com.example.greentasty.uikit.foundation.modifier.shimmer
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun LocationContainer(
    location: LocationModel,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    navigateDetail: ((String) -> Unit)? = null,
    content: (@Composable () -> Unit) = {}
) {

    CardContainer(

        vertical = Arrangement.spacedBy(BaseTheme.dimens.dp8),
        modifier = modifier
            .fillMaxWidth()
            .shimmer(isLoading)
            .applyIf(
                navigateDetail != null && !isLoading
            ) {
                clickable {
                    navigateDetail?.invoke(location.id)
                }
            },
        contentPadding = PaddingValues(
            bottom = BaseTheme.dimens.dp16,
        )
    ) {

        if (isLoading) {
            Spacer(BaseTheme.dimens.dish_image_height + BaseTheme.dimens.dp100)
            return@CardContainer
        }

        AsyncImage(
            model = location.imageUrl,
            contentDescription = location.address,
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

        content()
    }


}


@DefaultPreview
@Composable
private fun LocationContainerPreview() {

    LocationContainer(
        location = LocationModel.mock
    )

}