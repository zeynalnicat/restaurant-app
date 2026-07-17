package com.example.greentasty.feature.auth.login.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables


@Composable
fun ContinueWithGoogleButton(
    onClick: ()->Unit
){


    BaseButton(
        text = stringResource(Strings.auth_login_google),
        onClick = onClick,
        leadingIconRes = Drawables.icon_google,
        modifier = Modifier.fillMaxWidth(),
        style = ButtonStyle.Secondary
    )

}


@Composable
@DefaultPreview
private fun LoginButtonPreview(){
    ContinueWithGoogleButton(
        onClick = {}
    )
}