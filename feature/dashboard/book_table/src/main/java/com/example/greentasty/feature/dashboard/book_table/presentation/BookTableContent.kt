
package com.example.greentasty.feature.dashboard.book_table.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BookTableContent(
    state : BookTableContract.State,
    postIntent: (BookTableContract.Intent) -> Unit
) {
    Text(text = "Book Table Screen")
}
