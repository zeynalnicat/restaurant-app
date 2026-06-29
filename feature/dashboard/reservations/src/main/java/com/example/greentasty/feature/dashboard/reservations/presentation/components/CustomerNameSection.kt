package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun CustomerNameSection(
    value: String,
    onValueChange: (String) -> Unit,
    suggestions: List<CustomerModel> = emptyList(),
    onSuggestionSelected: (CustomerModel) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(BaseTheme.dimens.dp8)
    var containerWidth by remember { mutableIntStateOf(0) }
    val showSuggestions = suggestions.isNotEmpty() && value.isNotEmpty()
    val focusManager = LocalFocusManager.current

    Box(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .onGloballyPositioned { containerWidth = it.size.width }
                .clip(shape)
                .border(BaseTheme.dimens.dp1, BaseTheme.palette.green200, shape)
                .background(BaseTheme.palette.neutral100)
                .padding(BaseTheme.dimens.dp12),
        ) {
            BaseTextField(
                value = value,
                onValueChange = onValueChange,
                label = stringResource(Strings.new_reservation_customer_name_label),
                placeholder = stringResource(Strings.new_reservation_customer_name_placeholder),
                subLabel = stringResource(Strings.new_reservation_customer_name_hint),
                modifier = Modifier.fillMaxWidth(),
            )
        }

        DropdownMenu(
            expanded = showSuggestions,
            onDismissRequest = {},
            properties = PopupProperties(focusable = false),
            modifier = Modifier
                .width(with(LocalDensity.current) { containerWidth.toDp() - BaseTheme.dimens.dp24 })
                .heightIn(max = BaseTheme.dimens.dp48 * 3)
                .background(BaseTheme.palette.neutral0)
                .border(
                    BaseTheme.dimens.dp1,
                    BaseTheme.palette.neutral200,
                    RoundedCornerShape(BaseTheme.dimens.dp8),
                ),
            offset = DpOffset(x = BaseTheme.dimens.dp12, y = (-32).dp),
        ) {
            suggestions.forEachIndexed { index, suggestion ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = suggestion.fullName,
                            style = BaseTheme.style.s14Regular,
                            color = BaseTheme.palette.neutral900,
                        )
                    },
                    onClick = {
                        onSuggestionSelected(suggestion)
                        focusManager.clearFocus()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (index == 0) BaseTheme.palette.green100 else Color.Transparent,
                        ),
                )
            }
        }
    }
}

@DefaultPreview
@Composable
private fun CustomerNameSectionEmptyPreview() {
    CustomerNameSection(
        value = "",
        onValueChange = {},
    )
}

@DefaultPreview
@Composable
private fun CustomerNameSectionWithValuePreview() {
    CustomerNameSection(
        value = "Jonson",
        onValueChange = {},
        suggestions = listOf(
            CustomerModel("1", "Jonson", "Doe", ""),
            CustomerModel("2", "Jonson", "Morar", ""),
            CustomerModel("3", "Jonson", "Douglas", ""),
            CustomerModel("4", "Jonson", "Smith", ""),
            CustomerModel("5", "Jonson", "Brown", ""),
        ),
        onSuggestionSelected = {},
    )
}
