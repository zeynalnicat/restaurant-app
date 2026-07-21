package com.example.greentasty.uikit.foundation.constants

import androidx.compose.ui.tooling.preview.AndroidUiModes
import androidx.compose.ui.tooling.preview.Preview

@Retention(AnnotationRetention.BINARY)
@Preview(
    name = "Light mode",
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Preview(
    name = "Dark mode",
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showBackground = true
)
annotation class DefaultPreview