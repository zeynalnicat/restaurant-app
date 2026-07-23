package com.example.greentasty.uikit.components.providers

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.ComposableProvider
import com.example.greentasty.core.common.model.AccountInfo
import com.example.greentasty.core.common.model.AuthProvider

class AccountProvider(
    val accountInfo: AccountInfo
) : ComposableProvider {


    @Composable
    override fun Content(content: @Composable (() -> Unit)) {

        CompositionLocalProvider(
            LocalAccountInfo provides accountInfo
        ) {
            content()
        }
    }

}

val LocalAccountInfo =
    compositionLocalOf<AccountInfo> { AccountInfo("", AuthenticationRole.GUEST, AuthProvider.LOCAL) }