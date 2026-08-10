package com.example.validation.components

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
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.validation.model.PasswordStrength

@Composable
fun PasswordTextField(
    value: String,
    modifier: Modifier = Modifier,
    label: String = stringResource(Strings.auth_common_password),
    placeholder: String = stringResource(Strings.auth_login_password_hint),
    onValueChange: (String) -> Unit,
    enabled: Boolean = true,
    imeAction: ImeAction = ImeAction.Next,
    error: String? = null,
    errorTestTag: String? = null,
    passwordStrength: PasswordStrength? = null,
    showErrorBorder: Boolean = false,
    labelSuffix: (@Composable () -> Unit)? = null,
    onFocused: (() -> Unit)? = null,
) {


    var isPasswordVisible by remember { mutableStateOf(value = false) }
    var isFocused by remember { mutableStateOf(false) }

    BaseTextField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        showErrorBorder = (passwordStrength == PasswordStrength.Weak) || showErrorBorder,
        visualTransformation = if (isPasswordVisible)
            VisualTransformation.None
        else
            PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = imeAction
        ),
        error = error?.ui(),
        errorTestTag = errorTestTag,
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
        modifier = modifier
            .fillMaxWidth()
            .onFocusChanged {
                isFocused = it.isFocused
                if (it.isFocused) onFocused?.invoke()
            },
        placeholder = placeholder,
        labelSuffix = labelSuffix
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
