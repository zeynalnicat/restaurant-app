package com.example.greentasty.uikit.foundation.constants

import androidx.compose.ui.tooling.preview.AndroidUiModes
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "Light mode",
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
)
@Preview(
    name = "Dark mode",
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
)
annotation class DefaultPreview