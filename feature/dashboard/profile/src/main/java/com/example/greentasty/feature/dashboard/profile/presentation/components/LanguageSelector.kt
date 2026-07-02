package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import com.example.greentasty.feature.dashboard.profile.domain.model.LanguageType
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun LanguageSection(
    selected: LanguageType,
    onLanguageSelected: (LanguageType) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var buttonWidthPx by remember { mutableIntStateOf(0) }
    val density = LocalDensity.current


    Box(modifier = Modifier.wrapContentSize(Alignment.TopStart)) {

        BaseButton(
            onClick = { expanded = !expanded },
            text = selected.abb,
            leadingIconRes = selected.flag,
            style = ButtonStyle.Tertiary,
            modifier = Modifier.onGloballyPositioned { coordinates ->
                buttonWidthPx = coordinates.size.width
            }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.width(with(density) { buttonWidthPx.toDp() + BaseTheme.dimens.dp68 }).background(
                BaseTheme.palette.neutral100
            )
        ) {
            LanguageType.entries.forEach { lang ->
                DropdownMenuItem(
                    modifier = Modifier
                        .background(if (lang == selected) BaseTheme.palette.green100 else BaseTheme.palette.neutral100),
                    text = {
                        BaseText(text = lang.title.asString())
                    },
                    onClick = {
                        onLanguageSelected(lang)
                        expanded = false
                    },
                    leadingIcon = {
                        Image(
                            painter = painterResource(lang.flag),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.dp24)
                        )
                    }
                )
            }
        }
    }
}