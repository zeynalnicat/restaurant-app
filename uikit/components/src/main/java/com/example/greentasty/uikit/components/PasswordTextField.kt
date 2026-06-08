package com.example.greentasty.uikit.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.shared.components.PasswordStrength
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.DefaultPreview

import com.example.greentasty.uikit.foundation.constants.Drawables

@Composable
fun PasswordTextField(
    value: String,
    label: String = stringResource(Strings.auth_common_password),
    placeholder: String = stringResource(Strings.auth_login_password_hint),
    onValueChange: (String) -> Unit,
    enabled: Boolean = true,
    imeAction: ImeAction = ImeAction.Next,
    error: String? = null,
    passwordStrength: PasswordStrength? = null,
    showErrorBorder: Boolean = false
) {


    var isPasswordVisible by remember { mutableStateOf(false) }

    BaseTextField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        showErrorBorder = passwordStrength == PasswordStrength.WEAK || showErrorBorder,
        visualTransformation = if (isPasswordVisible)
            VisualTransformation.None
        else
            PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = imeAction
        ),
        error = error,
        enabled = enabled,
        trailingIcon = {
            IconButton(
                onClick = { isPasswordVisible = !isPasswordVisible }
            ) {
                Image(
                    painter = if (isPasswordVisible) painterResource(Drawables.icon_visible) else painterResource(
                        Drawables.icon_invisible
                    ),
                    contentDescription = null
                )
            }

        },
        modifier = Modifier.fillMaxWidth(),
        placeholder = placeholder,
        labelSuffix = {
            passwordStrength?.let { strength ->
                PasswordValidationItem(
                    text = stringResource(strength.title),
                    dotColor = strength.color
                )
            }
        }
    )
}

@DefaultPreview
@Composable
fun PasswordTextFieldPreview() {
    PasswordTextField(
        value = "",
        onValueChange = { },
    )
}