package com.example.greentasty.uikit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthRequiredBottomSheet(
    onDismiss: () -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    sheetState: SheetState,
) {
    BaseBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BaseTheme.dimens.dp16)
        ) {
            BaseButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(Strings.auth_login_title),
                onClick = onLoginClick
            )

            Spacer(BaseTheme.dimens.dp16)

            BaseButton(
                modifier = Modifier.fillMaxWidth(),
                style = ButtonStyle.Secondary,
                text = stringResource(Strings.auth_register_title),
                onClick = onRegisterClick
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@DefaultPreview
@Composable
private fun AuthRequiredBottomSheetPreview() {
    AuthRequiredBottomSheet(
        onDismiss = {},
        onLoginClick = {},
        onRegisterClick = {},
        sheetState = rememberModalBottomSheetState()
    )
}