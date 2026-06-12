package com.example.greentasty.uikit.components.pagination

import android.annotation.SuppressLint
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState

@SuppressLint("ComposableNaming")
@Composable
fun rememberPaginationTrigger(
    gridState: LazyGridState,
    isLast: Boolean,
    isLoadingMore: Boolean,
    loadMoreThreshold: Int = 4,
    onLoadMore: () -> Unit,
) {
    val updatedOnLoadMore by rememberUpdatedState(onLoadMore)

    val shouldLoadMore by remember(gridState, loadMoreThreshold) {
        derivedStateOf {
            val lastVisibleItem = gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
            val totalItems = gridState.layoutInfo.totalItemsCount
            lastVisibleItem != null && lastVisibleItem >= totalItems - loadMoreThreshold
        }
    }

    LaunchedEffect(shouldLoadMore) {
        if (shouldLoadMore && !isLast && !isLoadingMore) {
            updatedOnLoadMore()
        }
    }
}