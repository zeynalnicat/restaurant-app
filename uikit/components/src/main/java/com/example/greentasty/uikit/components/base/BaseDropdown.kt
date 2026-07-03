package com.example.greentasty.uikit.components.base

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun <T> BaseDropdown(
    items: List<T>,
    selectedItem: T?,
    onItemSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    itemLabel: @Composable (T) -> String = { it.toString() },
    placeholder: String = "",
    borderColor: Color = BaseTheme.palette.neutral200,
    itemColor: Color = BaseTheme.palette.neutral900,
    disabledTextColor: Color = BaseTheme.palette.neutral400,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
) {
    var expanded by remember { mutableStateOf(false) }
    var textFieldWidth by remember { mutableIntStateOf(0) }

    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "rotation"
    )

    val fieldShape = RoundedCornerShape(BaseTheme.dimens.dp8)

    val borderColor = when {
        expanded -> BaseTheme.palette.green200
        else -> borderColor
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
    ) {
        label?.let {
            Text(
                text = it,
                style = BaseTheme.style.s14Medium,
                color = BaseTheme.palette.neutral900
            )
        }

        Box {
            val contentColor = if (enabled) {
                if (selectedItem != null) itemColor else disabledTextColor
            } else {
                disabledTextColor
            }

            val iconColor = if (enabled) {
                BaseTheme.palette.neutral900
            } else {
                disabledTextColor
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(BaseTheme.dimens.dp48)
                    .onGloballyPositioned { coordinates ->
                        textFieldWidth = coordinates.size.width
                    }
                    .clip(fieldShape)
                    .border(
                        width = BaseTheme.dimens.dp1,
                        color = if (enabled) borderColor else BaseTheme.palette.neutral200,
                        shape = fieldShape
                    )
                    .background(if (enabled) BaseTheme.palette.neutral0 else BaseTheme.palette.neutral100)
                    .clickable(enabled = enabled) { expanded = !expanded }
                    .padding(horizontal = BaseTheme.dimens.dp12),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12)
            ) {
                leadingIcon?.let {
                    Icon(
                        modifier = Modifier.size(BaseTheme.dimens.dp24),
                        imageVector = it,
                        contentDescription = null,
                        tint = iconColor,
                    )
                }

                Text(
                    text = selectedItem?.let { itemLabel(it) } ?: placeholder,
                    style = BaseTheme.style.s14Regular,
                    color = contentColor,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = ImageVector.vectorResource(id = Drawables.icon_arrow_down),
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier
                        .rotate(rotation)
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .width(with(LocalDensity.current) { textFieldWidth.toDp() })
                    .background(BaseTheme.palette.neutral0)
            ) {
                items.forEach { item ->
                    val isSelected = item == selectedItem
                    BaseDropdownItem(
                        text = itemLabel(item),
                        isSelected = isSelected,
                        onClick = {
                            onItemSelected(item)
                            expanded = false
                        },
                    )
                }
            }
        }
    }
}

@Composable
fun BaseDropdownItem(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier


) {
    DropdownMenuItem(
        text = {
            Text(
                text = text,
                style = BaseTheme.style.s14Regular,
                color = BaseTheme.palette.neutral900
            )
        },
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .background(if (isSelected) BaseTheme.palette.green100 else Color.Transparent)
    )
}

@DefaultPreview
@Composable
private fun BaseDropdownPreview() {
    val items = listOf("Option 1", "Option 2", "Option 3")
    var selectedItem by remember { mutableStateOf<String?>(null) }

    Box(modifier = Modifier.padding(16.dp)) {
        BaseDropdown(
            label = "Location",
            items = items,
            selectedItem = selectedItem,
            onItemSelected = { selectedItem = it },
            placeholder = "Select location",
            leadingIcon = ImageVector.vectorResource(id = Drawables.icon_location)
        )
    }
}
