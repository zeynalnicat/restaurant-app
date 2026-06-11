package com.example.greentasty.uikit.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun FilterTag(
    tag: String,
    isSelected: Boolean,
    onSelected: () -> Unit

) {

    BaseButton(
        text = tag,
        onClick = onSelected,
        height = BaseTheme.dimens.dp32,
        style = if (isSelected) ButtonStyle.Primary else ButtonStyle.Secondary,
        shape = RoundedCornerShape(BaseTheme.dimens.dp96)
    )

}


@DefaultPreview
@Composable
private fun FilterTagSelectedPreview() {

    FilterTag(tag = "Pizza", isSelected = true, onSelected = {})
}

@DefaultPreview
@Composable
private fun FilterTagPreview() {

    FilterTag(tag = "Pizza", isSelected = false, onSelected = {})
}