package com.example.greentasty.uikit.components.base

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseTabView(
    tabs: List<String>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        SecondaryTabRow(
            selectedTabIndex = selectedIndex,
            modifier = Modifier.background(
                color = BaseTheme.palette.neutral0
            ),
            containerColor = Color.Transparent,
            contentColor = BaseTheme.palette.green200,
            indicator = {
                HorizontalDivider(
                    modifier = Modifier.tabIndicatorOffset(
                        selectedTabIndex = selectedIndex,
                        matchContentSize = true
                    ),
                    thickness = BaseTheme.dimens.dp1,
                    color = BaseTheme.palette.green200
                )
            },
            divider = {
                HorizontalDivider(
                    thickness = BaseTheme.dimens.dp1,
                    color = BaseTheme.palette.neutral200
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                val isSelected = index == selectedIndex
                Tab(
                    modifier = Modifier.background(
                        color = Color.Transparent
                    ),
                    selected = isSelected,
                    onClick = { onTabSelected(index) },
                    text = {
                        BaseText(
                            text = title,
                            style = BaseTheme.style.s16Medium,
                            color = if (isSelected) BaseTheme.palette.green200
                            else BaseTheme.palette.neutral900
                        )
                    }
                )
            }
        }
    }
}

@DefaultPreview
@Composable
private fun BaseTabViewPreview() {
    BaseTabView(
        tabs = listOf("Tab 1", "Tab 2", "Tab 3"),
        selectedIndex = 0,
        onTabSelected = {}
    )
}