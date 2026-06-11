package com.example.greentasty.uikit.components.base

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseAppBar(
    modifier: Modifier = Modifier,
    title: String = "",
    paddingHorizontal: PaddingValues = PaddingValues(
        horizontal = BaseTheme.dimens.dp16,
    ),
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    leadingArrangement: Arrangement.Horizontal = Arrangement.Start,
    trailingArrangement: Arrangement.Horizontal = Arrangement.End,
    backgroundColor: Color = BaseTheme.palette.neutral100,
    leading: (@Composable RowScope.() -> Unit)? = null,
    trailing: (@Composable RowScope.() -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(color = backgroundColor),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(
                    vertical = BaseTheme.dimens.dp8,
                )
                .padding(
                    paddingValues = paddingHorizontal,
                ),
            verticalAlignment = verticalAlignment,
        ) {
            leading?.let {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = leadingArrangement,
                    verticalAlignment = verticalAlignment,
                ) {
                    leading()
                }
            } ?: Spacer(modifier = Modifier.weight(1f))


            if (title.isNotEmpty()) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        maxLines = 1,
                        style = BaseTheme.style.s20Medium
                    )
                }

                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        maxLines = 1,
                        style = BaseTheme.style.s20Medium
                    )
                }

                trailing?.let {
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = trailingArrangement,
                        verticalAlignment = verticalAlignment,
                    ) {
                        trailing()
                    }
                } ?: if (title.isNotEmpty()) Spacer(modifier = Modifier.weight(1f)) else Unit
            }
        }
    }

}

@DefaultPreview
@Composable
private fun BaseAppBarPreview() {
    BaseAppBar(
        title = "App Bar Title",
        leading = {
            Text(
                text = "Leading",
                style = BaseTheme.style.s14Regular,
            )
        },
        trailing = {
            Text(
                text = "Trailing",
                style = BaseTheme.style.s14Regular,
            )
        },
    )
}
