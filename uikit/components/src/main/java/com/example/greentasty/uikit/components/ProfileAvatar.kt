package com.example.greentasty.uikit.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import coil3.compose.AsyncImage
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun ProfileAvatar(
    uri: String?,
    size: Dp = BaseTheme.dimens.dp32,
) {

    Box(
        modifier = Modifier
            .size(size)
            .background(BaseTheme.palette.neutral400, CircleShape)
            .clip(CircleShape),
    ) {


        if (
            uri.isNullOrEmpty()
        ) {
            Box(

                modifier = Modifier
                    .size(size)
                    .padding(BaseTheme.dimens.dp12)
            ) {

                Image(
                    painter = painterResource(Drawables.icon_default_profile),
                    contentDescription = null,

                    )
            }
        } else {
            AsyncImage(
                model = uri,
                contentDescription = null,
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }
    }


}
