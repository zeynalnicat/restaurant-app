package com.example.greentasty.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun CardContainer(
    modifier: Modifier = Modifier,
    horizontal: Alignment.Horizontal = Alignment.Start,
    vertical: Arrangement.Vertical = Arrangement.Top,
    contentPadding: PaddingValues = PaddingValues(BaseTheme.dimens.dp16),
    content: @Composable ColumnScope.() -> Unit
) {

    Box(
        modifier = modifier
            .background(
                color = BaseTheme.palette.neutral0,
                shape = RoundedCornerShape(BaseTheme.dimens.dp16)
            )
            .clip(RoundedCornerShape(BaseTheme.dimens.dp16))
    ) {

        Column(
            verticalArrangement = vertical,
            horizontalAlignment = horizontal,
            modifier = modifier
                .fillMaxWidth()
                .padding(contentPadding),
            content = content
        )

    }

}