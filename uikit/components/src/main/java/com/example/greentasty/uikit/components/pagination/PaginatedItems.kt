package com.example.greentasty.uikit.components.pagination

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.greentasty.uikit.components.base.BaseCircularProgress
import com.example.greentasty.uikit.foundation.theme.BaseTheme


fun <T> LazyGridScope.paginatedItems(
    contentItems: List<T>,
    isLoadingMore: Boolean,

    key: (T) -> Any,
    columns: Int = 2,
    bottomContent: (@Composable () -> Unit)? = null,
    content: @Composable (T, Int) -> Unit,

    ) {




    items(
        count = contentItems.size,
        key = { index -> key(contentItems[index]) }
    ) { index ->
        content(contentItems[index], index)
    }

    if (isLoadingMore) {
        item(span = { GridItemSpan(columns) }) {
            bottomContent?.invoke() ?: Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                BaseCircularProgress(
                    color = BaseTheme.palette.green200,
                    modifier = Modifier.size(BaseTheme.dimens.dp40)
                )
            }
        }
    }


}





