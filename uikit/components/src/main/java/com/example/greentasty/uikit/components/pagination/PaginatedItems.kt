package com.example.greentasty.uikit.components.pagination

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.greentasty.uikit.components.base.BaseCircularProgress
import com.example.greentasty.uikit.foundation.theme.BaseTheme


fun <T> LazyGridScope.paginatedItems(
    contentItems: List<T>,
    isLoadingMore: Boolean,
    key: ((Int, T) -> Any)? = null,
    columns: Int = 2,
    spans: Int = 1,
    itemSpacing: Dp = BaseTheme.dimens.dp12,
    bottomContent: (@Composable () -> Unit)? = null,
    content: @Composable (T, Int) -> Unit
) {

    items(
        span = { GridItemSpan(spans) },
        count = contentItems.size,
        key = key?.let { k -> { index -> k(index, contentItems[index]) } }
    ) { index ->

        val isLeft = index % columns == 0
        val isRight = !isLeft

        Box(
            modifier = Modifier.padding(
                start = if (isLeft) BaseTheme.dimens.dp16 else itemSpacing / 2,
                end = if (isRight) BaseTheme.dimens.dp16 else itemSpacing / 2,
                top = if (index < columns) 0.dp else itemSpacing,
            )
        ) {
            content(contentItems[index], index)
        }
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





