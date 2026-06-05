package com.example.register

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.greentasty.uikit.foundation.constants.DefaultPreview

@Composable
fun RegistrationScreen(modifier: Modifier = Modifier) {

    RegistrationContent()

}

@DefaultPreview
@Composable
fun RegistrationScreenPreview() {
    RegistrationScreen()
}