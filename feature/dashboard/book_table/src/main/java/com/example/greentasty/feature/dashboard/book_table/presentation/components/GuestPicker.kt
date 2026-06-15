package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun GuestPicker(
    count: Int,
    onCountChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
    borderColor: Color = BaseTheme.palette.neutral400,
    iconColor: Color = BaseTheme.palette.neutral900,
    minCount: Int = 1,
    maxCount: Int = 10,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.dp48)
            .clip(RoundedCornerShape(BaseTheme.dimens.dp8))
            .border(
                width = BaseTheme.dimens.dp1,
                color = borderColor,
                shape = RoundedCornerShape(BaseTheme.dimens.dp8)
            )
            .background(BaseTheme.palette.neutral0)
            .padding(horizontal = BaseTheme.dimens.dp12),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(Drawables.icon_people),
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(BaseTheme.dimens.dp24)
        )

        Text(
            text = stringResource(Strings.reservation_guests),
            style = BaseTheme.style.s14Regular,
            color = BaseTheme.palette.neutral900,
            modifier = Modifier.weight(1f)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
        ) {
            CounterButton(
                icon = ImageVector.vectorResource(Drawables.icon_minus),
                onClick = { onCountChanged(count - 1) },
                enabled = count > minCount
            )

            Text(
                text = count.toString(),
                style = BaseTheme.style.s14Medium,
                modifier = Modifier.widthIn(min = BaseTheme.dimens.dp16),
                textAlign = TextAlign.Center
            )

            CounterButton(
                icon = ImageVector.vectorResource(Drawables.icon_plus),
                onClick = { onCountChanged(count + 1) },
                enabled = count < maxCount
            )
        }
    }
}

@DefaultPreview
@Composable fun GuestPickerPreview() {
    GuestPicker(
        count = 2,
        onCountChanged = {}
    )
}