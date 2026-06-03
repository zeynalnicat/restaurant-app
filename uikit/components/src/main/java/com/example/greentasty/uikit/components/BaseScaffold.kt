package com.example.greentasty.uikit.components


import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.modifier.applyIf
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseScaffold(
    modifier: Modifier = Modifier,
    containerColor: Color = BaseTheme.palette.neutral100,
    contentColor: Color = BaseTheme.palette.neutral900,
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
        floatingActionButtonPosition = floatingActionButtonPosition
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingValues)
                .padding(BaseTheme.dimens.dp16)
                .applyIf(
                    scrollState!=null
                ){
                    verticalScroll(scrollState!!)
                }
        ) {
            content()
        }
    }


}