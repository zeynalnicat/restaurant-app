package com.example.greentasty.feature.dashboard.cart.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun SubmittedOrderActionMenu(
    onEdit: () -> Unit,
    onCancel: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(BaseTheme.dimens.dp16),
        color = BaseTheme.palette.neutral100,
        shadowElevation = BaseTheme.dimens.dp12,
        modifier = Modifier.width(BaseTheme.dimens.dialog_width)
    ) {
        Column(modifier = Modifier.padding(vertical = BaseTheme.dimens.dp8)) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onEdit)
                    .padding(horizontal = BaseTheme.dimens.dp20, vertical = BaseTheme.dimens.dp16),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(Drawables.icon_edit),
                    contentDescription = "",
                    modifier = Modifier.size(BaseTheme.dimens.dp20),
                    tint = BaseTheme.palette.neutral900
                )
                Spacer(BaseTheme.dimens.dp16)
                BaseText(
                    text = stringResource(Strings.common_edit),
                    style = BaseTheme.style.s12Medium,
                )
            }

            HorizontalDivider(
                color = BaseTheme.palette.neutral100,
                thickness = BaseTheme.dimens.dp1,
                modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp12)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onCancel)
                    .padding(horizontal = BaseTheme.dimens.dp20, vertical = BaseTheme.dimens.dp16),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(Drawables.icon_cancel),
                    contentDescription = stringResource(Strings.common_cancel),
                    modifier = Modifier.size(BaseTheme.dimens.dp20),
                    tint = BaseTheme.palette.neutral900
                )
                Spacer(BaseTheme.dimens.dp16)
                BaseText(
                    text = stringResource(Strings.common_cancel),
                    style = BaseTheme.style.s12Medium,
                )
            }
        }
    }
}
