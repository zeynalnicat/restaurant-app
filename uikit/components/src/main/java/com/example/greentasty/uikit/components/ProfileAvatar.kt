package com.example.greentasty.uikit.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import coil3.compose.AsyncImage
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.palette.uniqueHue
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.github.ajalt.colormath.extensions.android.composecolor.toComposeColor
import com.github.ajalt.colormath.model.Oklch


@Composable
fun ProfileAvatar(
    uri: String?,
    fullName: String? = null,
    size: Dp = BaseTheme.dimens.dp32,
    textStyle: TextStyle = BaseTheme.style.s18SemiBold
) {

    var imageLoadFailed by remember(uri) { mutableStateOf(false) }

    if (!uri.isNullOrEmpty() && !imageLoadFailed) {
        Box(
            modifier = Modifier
                .size(size)
                .background(BaseTheme.palette.neutral400, CircleShape)
                .clip(CircleShape),
        ) {
            AsyncImage(
                model = uri,
                contentDescription = null,
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop,
                onError = {
                    imageLoadFailed = true
                }
            )
        }
    } else if (!fullName.isNullOrEmpty()) {
        val hue = remember(fullName) { fullName.uniqueHue() }

        val gradient = remember(hue) {
            Brush.linearGradient(
                colors = listOf(
                    Oklch(l = 0.9, c = 0.07, h = hue).toComposeColor(),
                    Oklch(l = 0.82, c = 0.11, h = hue).toComposeColor(),
                ),
            )
        }

        val contentColor = remember(hue) {
            Oklch(l = 0.4, c = 0.16, h = hue).toComposeColor()
        }
        Box(
            modifier = Modifier
                .size(size)
                .background(gradient, CircleShape)
                .clip(CircleShape),
            contentAlignment = Alignment.Center
        ) {

            BaseText(
                text = fullName.first().toString(),
                style = textStyle,
                color = contentColor
            )


        }
    } else {

        Box(
            modifier = Modifier
                .size(size)
                .background(BaseTheme.palette.neutral400, CircleShape)
                .clip(CircleShape),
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
        }

    }


}

@Composable
@DefaultPreview
private fun ProfileAvatarPreview() {
    val fullNames = listOf(
        "John Doe",
        "Jane Smith",
        "Alice Johnson",
        "Bob Brown",
        "Eva Green",
        "Nijat Zeynalli"
    )


    Column {
        fullNames.forEach {
            ProfileAvatar(
                uri = null,
                fullName = it,
            )

            Spacer(BaseTheme.dimens.dp16)
        }
    }


}
