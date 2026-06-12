package com.example.greentasty.uikit.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Shape
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun FilterTag(
    tag: String,
    isSelected: Boolean,
    selectedStyle: ButtonStyle = ButtonStyle.Primary,
    unselectedStyle: ButtonStyle = ButtonStyle.Tertiary,
    onSelected: () -> Unit,
    shape: Shape = RoundedCornerShape(BaseTheme.dimens.dp96)

) {

    BaseButton(
        text = tag,
        onClick = onSelected,
        height = BaseTheme.dimens.dp32,
        style = if (isSelected) selectedStyle else unselectedStyle,
        shape = shape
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