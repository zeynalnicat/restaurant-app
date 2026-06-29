package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun CustomerTypeOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(BaseTheme.dimens.dp8)
    val borderColor = if (selected) BaseTheme.palette.green200 else BaseTheme.palette.neutral200

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.dp48)
            .clip(shape)
            .border(BaseTheme.dimens.dp1, borderColor, shape)
            .background(BaseTheme.palette.neutral0)
            .clickable(onClick = onClick)
            .padding(horizontal = BaseTheme.dimens.dp12),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12),
    ) {
        RadioButton(
            selected = selected,
            onClick = null,
            colors = RadioButtonDefaults.colors(
                selectedColor = BaseTheme.palette.green200,
                unselectedColor = BaseTheme.palette.neutral400,
            ),
        )
        Text(
            text = label,
            style = BaseTheme.style.s14Regular,
            color = BaseTheme.palette.neutral900,
        )
    }
}

@DefaultPreview
@Composable
private fun CustomerTypeOptionUnselectedPreview() {
    Column(verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)) {
        CustomerTypeOption(
            label = "Visitor",
            selected = false,
            onClick = {},
        )
    }
}

@DefaultPreview
@Composable
private fun CustomerTypeOptionSelectedPreview() {
    Column(verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)) {
        CustomerTypeOption(
            label = "Existing Customer",
            selected = true,
            onClick = {},
        )
    }
}
