package com.example.greentasty.uikit.components.base


import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.greentasty.uikit.foundation.modifier.applyIf
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseScaffold(
    modifier: Modifier = Modifier,
    containerColor: Color = BaseTheme.palette.neutral100,
    contentColor: Color = BaseTheme.palette.neutral900,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    rootScaffold: Boolean = false,
    applyImePadding: Boolean = false,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    scrollState: ScrollState? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    Scaffold(
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        topBar = topBar,
        bottomBar = bottomBar,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        contentWindowInsets = if (rootScaffold) {
            WindowInsets.systemBars
        } else {
            WindowInsets(0, 0, 0, 0)
        },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .applyIf(!rootScaffold) { padding(paddingValues) }
                .applyIf(applyImePadding) { imePadding() }
                .applyIf(scrollState != null) { verticalScroll(scrollState!!) }
                .padding(contentPadding),
            verticalArrangement = verticalArrangement
        ) {
            content()
        }
    }
}