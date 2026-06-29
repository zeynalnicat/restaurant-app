package com.example.greentasty.uikit.components.base

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BasePullToRefresh(
    isRefreshing: Boolean,
    onRefresh: ()-> Unit,
    content: @Composable BoxScope.() -> Unit,
) {

    val state = rememberPullToRefreshState()

    Box(
        modifier = Modifier.pullToRefresh(
            state = state,
            isRefreshing = isRefreshing,
            onRefresh = onRefresh
        ),
    ) {
        content()
        Indicator(
            containerColor = BaseTheme.palette.neutral100,
            color = BaseTheme.palette.green200,
            modifier = Modifier.align(Alignment.TopCenter),
            isRefreshing = isRefreshing,
            state = state,
        )

    }

}