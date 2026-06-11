package com.example.greentasty.uikit.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun NoContentContainer(
    title: String,
    description: String,
    @DrawableRes iconRes: Int? = null,
    actionTitle: String? = null,
    action: (() -> Unit)? = null,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {


        iconRes?.let {
            Image(
                painter = painterResource(iconRes),
                contentDescription = title,
                modifier = Modifier.size(BaseTheme.dimens.no_content_image_size)
            )

        }

        Spacer(BaseTheme.dimens.dp12)

        BaseText(
            text = title,
            style = BaseTheme.style.s16Medium
        )

        Spacer(BaseTheme.dimens.dp4)

        BaseText(
            text = description,
            style = BaseTheme.style.s14Regular,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center

        )

        Spacer(BaseTheme.dimens.dp12)

        actionTitle?.let {
            Spacer(BaseTheme.dimens.dp12)
            BaseButton(
                modifier = Modifier.fillMaxWidth(),
                text = actionTitle,
                onClick = { action?.invoke() }
            )
        }



    }
}