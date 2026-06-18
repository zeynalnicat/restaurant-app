package com.example.greentasty.uikit.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun SuccessContainer(
    message: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {

    val shape = RoundedCornerShape(BaseTheme.dimens.dp8)

    Box(
        modifier = modifier
            .background(BaseTheme.palette.green100, shape =shape )
            .border(
                width = BaseTheme.dimens.dp1,
                color = BaseTheme.palette.green200,
                shape = shape
            )
            .clip(
                shape = shape
            ),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
            modifier = Modifier
                .fillMaxWidth()
                .padding(BaseTheme.dimens.dp10)
        ) {

            Image(
                painter = painterResource(Drawables.icon_success),
                contentDescription = ""
            )
            Column(
                modifier = Modifier.fillMaxWidth().weight(1f),
            ) {

                BaseText(
                    text = stringResource(Strings.common_success),
                    style = BaseTheme.style.s14Medium
                )

                Spacer(BaseTheme.dimens.dp8)

                BaseText(
                    text = message,
                )
            }

            BaseIconButton(
                modifier = Modifier.size(BaseTheme.dimens.dp10),
                color = BaseTheme.palette.neutral900,
                iconRes = Drawables.icon_cancel,
            ) {
                onDismiss()
            }


        }
    }
}

@DefaultPreview
@Composable
private fun SuccessContainerPreview(){

    SuccessContainer(
        message = "Your dish has been added to the cart successfully.",
        onDismiss = {}
    )

}