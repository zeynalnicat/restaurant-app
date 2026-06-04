package com.example.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.greentasty.feature.auth.shared.components.PasswordTextField
import com.example.greentasty.feature.auth.shared.components.PasswordValidationContent
import com.example.greentasty.feature.auth.shared.components.PasswordValidationItem
import com.example.greentasty.uikit.components.BaseAppBar
import com.example.greentasty.uikit.components.BaseButton
import com.example.greentasty.uikit.components.BaseScaffold
import com.example.greentasty.uikit.components.BaseTextField
import com.example.greentasty.uikit.components.TextWithLink
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun RegistrationScreen(modifier: Modifier = Modifier) {
    BaseScaffold(
        topBar = {
            BaseAppBar(
                title = "Create an Account",
                leading = {
                    Image(
                        modifier = Modifier.size(BaseTheme.dimens.dp48),
                        imageVector = ImageVector.vectorResource(Drawables.logo),
                        contentDescription = "Logo",
                    )
                }
            )
        }
    ) {
        RegistrationContent()
    }

}

@DefaultPreview
@Composable
fun RegistrationScreenPreview() {
    RegistrationScreen()
}