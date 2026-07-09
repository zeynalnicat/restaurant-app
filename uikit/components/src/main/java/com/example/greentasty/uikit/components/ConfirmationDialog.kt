package com.example.greentasty.uikit.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseDialog
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
 fun ConfirmationDialog(
    onDismiss: () -> Unit,
    confirmationText: String,
    onConfirm: () -> Unit,
) {
    BaseDialog(onDismiss = onDismiss) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BaseText(
                text = stringResource(Strings.common_confirm),
                style = BaseTheme.style.s20SemiBold,
            )

            BaseIconButton(
                iconRes = Drawables.icon_cancel,
                onClick = onDismiss,
                color = BaseTheme.palette.neutral900
            )
        }

        Spacer(BaseTheme.dimens.dp12)


        BaseText(
            text = confirmationText
        )

        Spacer(BaseTheme.dimens.dp24)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12)
        ) {
            BaseButton(
                onClick = onDismiss,
                text = stringResource(Strings.common_no),
                modifier = Modifier.weight(1f),
                style = ButtonStyle.Secondary
            )

            BaseButton(
                onClick = onConfirm,
                text = stringResource(Strings.common_yes_cancel),
                modifier = Modifier.weight(1f),
            )

        }
    }
}