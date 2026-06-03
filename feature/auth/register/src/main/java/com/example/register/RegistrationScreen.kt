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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.shared.components.PasswordTextField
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

@Composable
fun RegistrationContent(modifier: Modifier = Modifier) {
    BaseTextField(
        value = TextFieldValue(),
        onValueChange = { },
        label = "First Name",
        placeholder = "Enter your First Name",
        subLabel = "e.g. Jonson",
        modifier = Modifier.fillMaxWidth(),
    )

    Spacer(Modifier.height(8.dp))

    BaseTextField(
        value = TextFieldValue(),
        onValueChange = { },
        label = "Last Name",
        placeholder = "Enter your Last Name",
        subLabel = "e.g. Jonson",
        modifier = Modifier.fillMaxWidth(),
    )

    Spacer(Modifier.height(8.dp))

    BaseTextField(
        value = TextFieldValue(),
        onValueChange = { },
        label = "Email",
        placeholder = "Enter your Email",
        subLabel = "e.g. username@domain.com",
        modifier = Modifier.fillMaxWidth(),
    )

    Spacer(Modifier.height(8.dp))

    PasswordTextField(
        value = TextFieldValue(),
        onValueChange = { }
    )

    Spacer(Modifier.height(8.dp))

    PasswordTextField(
        value = TextFieldValue(),
        onValueChange = { }
    )

    Spacer(Modifier.height(16.dp))

    BaseButton(
        modifier = Modifier.fillMaxWidth(),
        text = "Create an Account",
        onClick = {}
    )

    Spacer(Modifier.height(16.dp))

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Already have an account?",
            style = BaseTheme.style.s12Regular,
        )

        TextWithLink(
            text = "Login",
            action = {}
        )

        Text(
            text = "instead",
            style = BaseTheme.style.s12Regular,
        )


    }

}

@DefaultPreview
@Composable
fun RegistrationScreenPreview() {
    RegistrationScreen()
}