package com.example.greentasty.uikit.components.base

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.ui
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    error: UiText? = null,
    errorTestTag: String? = null,
    showErrorBorder: Boolean = false,
    subLabel: String? = null,
    textStyle: TextStyle = BaseTheme.style.s14Regular,
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.Text,
        imeAction = ImeAction.Next
    ),
    visualTransformation: VisualTransformation = VisualTransformation.None,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    labelSuffix: (@Composable () -> Unit)? = null,
) {

    var isFocused by remember { mutableStateOf(false) }

    val fieldShape = RoundedCornerShape(BaseTheme.dimens.dp8)

    val borderColor = when {
        value.isEmpty() -> BaseTheme.palette.neutral400
        error != null || showErrorBorder -> BaseTheme.palette.red400
        !isFocused -> BaseTheme.palette.neutral400
        else  -> BaseTheme.palette.green200
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {
            BaseText(text = label, modifier = Modifier.weight(1f), style = BaseTheme.style.s14Medium)
            labelSuffix?.invoke()
        }

        TextField(
            value = value,
            onValueChange = onValueChange,
            textStyle = textStyle,
            placeholder = { BaseText(text = placeholder) },
            leadingIcon = leadingIcon,
            maxLines = 1,
            visualTransformation = visualTransformation,
            singleLine = true,
            enabled = enabled,
            trailingIcon = trailingIcon,
            keyboardOptions = keyboardOptions,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = BaseTheme.palette.neutral0,
                unfocusedContainerColor = BaseTheme.palette.neutral0,
                disabledContainerColor = BaseTheme.palette.neutral200,
                focusedIndicatorColor = BaseTheme.palette.neutral0,
                unfocusedIndicatorColor = BaseTheme.palette.neutral0,
                disabledIndicatorColor = BaseTheme.palette.neutral200,
                unfocusedPlaceholderColor = BaseTheme.palette.neutral400,
                disabledPlaceholderColor = BaseTheme.palette.neutral200,
                disabledTextColor = BaseTheme.palette.neutral200,
            ),
            modifier = modifier
                .onFocusChanged { isFocused = it.isFocused }
                .clip(fieldShape)
                .border(
                    width = BaseTheme.dimens.dp1,
                    color = borderColor,
                    shape = fieldShape
                )
                .background(BaseTheme.palette.neutral0)
        )

        subLabel?.let {
            if(error==null){
                BaseText(
                    text = it,
                    style = BaseTheme.style.s12Regular,
                    color = BaseTheme.palette.neutral400
                )
            }

        }

        error?.let {
            BaseText(
                text = it,
                style = BaseTheme.style.s12Regular,
                color = BaseTheme.palette.red400,
                modifier = if (errorTestTag != null) Modifier.testTag(errorTestTag) else Modifier
            )
        }

    }


}


@DefaultPreview
@Composable
private fun BaseTextFieldErrorPreview() {

    Column(
        modifier = Modifier.padding(BaseTheme.dimens.dp8)
    ) {
        BaseTextField(
            value = "",
            onValueChange = {},
            label = "Label",
            placeholder = "Placeholder",
            subLabel = "Sublabel",
            error = "Error".ui(),
        )
    }


}


@DefaultPreview
@Composable
private fun BaseTextFieldPreview() {

    Column(
        modifier = Modifier.padding(BaseTheme.dimens.dp8)
    ) {
        BaseTextField(
            value = "",
            onValueChange = {},
            label = "Label",
            placeholder = "Placeholder",
            subLabel = "Sublabel",
        )
    }

}