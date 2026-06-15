package com.example.greentasty.feature.dashboard.book_table.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ModalSectionHeader(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    subDescription: String? = null
) {
    Column(modifier = modifier.fillMaxWidth()) {
        BaseText(
            text = title,
            style = BaseTheme.style.s16Medium,
            color = BaseTheme.palette.neutral900
        )
        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp4))
        BaseText(
            text = description,
            style = BaseTheme.style.s14Regular,
            color = BaseTheme.palette.neutral900
        )
        subDescription?.let {
            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp2))
            BaseText(
                text = it,
                style = BaseTheme.style.s14Regular,
                color = BaseTheme.palette.neutral900
            )
        }
    }
}

@DefaultPreview
@Composable
fun ModalSectionHeaderPreview() {
    ModalSectionHeader(
        title = "Guests",
        description = "Please specify the number of guests.",
        subDescription = "Table seating capacity: 4 people"
    )
}
