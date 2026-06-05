package com.example.greentasty.feature.auth.shared.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun PasswordValidationItem(
    modifier: Modifier = Modifier,
    text: String,
    isValid: Boolean
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        RequirementDot()
        Text(
            text = text,
            style = BaseTheme.style.s12Light
        )

    }
}

@Composable
fun RequirementDot(modifier: Modifier = Modifier, color: Color = BaseTheme.palette.neutral400) {
    Canvas(modifier = modifier.size(8.dp)) {
        drawCircle(color = color)
    }
}

@DefaultPreview
@Composable
private fun PasswordValidationItemPreview() {
    PasswordValidationItem(
        text = stringResource(Strings.auth_validation_password_min_length),
        isValid = false
    )
}