package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.foundation.constants.ThemeMode
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.greentasty.uikit.foundation.theme.LocalPalette

@Composable
fun DarkModeToggle(
    themeMode: ThemeMode,
    onToggle: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalPalette.current
    val isDark = themeMode == ThemeMode.DARK

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {


        Icon(
            imageVector = if (isDark) Icons.Filled.DarkMode else Icons.Filled.LightMode,
            contentDescription = null,
            tint = palette.neutral900
        )
        Spacer(BaseTheme.dimens.dp8)
        Switch(
            checked = isDark,
            onCheckedChange = {
                onToggle(if (it) ThemeMode.DARK else ThemeMode.LIGHT)
            },
            colors = SwitchDefaults.colors(
                checkedThumbColor = palette.green500,
                checkedTrackColor = palette.neutral200,
                uncheckedThumbColor = palette.neutral400,
                uncheckedTrackColor = palette.neutral200
            )
        )
    }
}