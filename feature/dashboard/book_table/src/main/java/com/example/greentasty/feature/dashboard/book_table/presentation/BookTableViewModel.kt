package com.example.greentasty.feature.dashboard.book_table.presentation

import BaseViewModel
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class BookTableViewModel :
    BaseViewModel<BookTableContract.State, BookTableContract.Intent, BookTableContract.Effect>(
        BookTableContract.State()
    ) {
    override suspend fun handleIntent(intent: BookTableContract.Intent) {
        TODO("Not yet implemented")
    }


}