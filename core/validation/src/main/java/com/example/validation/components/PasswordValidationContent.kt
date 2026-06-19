package com.example.validation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.validation.model.PasswordValidationRule

@Composable
fun PasswordValidationContent(modifier: Modifier = Modifier, rules: List<PasswordValidationRule>) {
    Column(modifier) {
        for (rule in rules) {
            PasswordValidationItem(
                text = stringResource(rule.titleResId),
                dotColor = rule.status.color,
                textColor = rule.status.color,
            )
        }
    }
}


@DefaultPreview
@Composable
fun PasswordValidationContentPreview() {
    PasswordValidationContent(
        rules = emptyList()
    )
}
