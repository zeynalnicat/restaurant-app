package com.example.greentasty.feature.dashboard.shared.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.util.toCleanString
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel
import com.example.greentasty.uikit.components.ProfileAvatar
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun FeedbackWaiterDetail(
    waiterDetails: WaiterDetailsModel,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp16)
    ) {
        ProfileAvatar(
            fullName = waiterDetails.firstName,
            uri = waiterDetails.imageUrl,
            size = BaseTheme.dimens.dp88,
            textStyle = BaseTheme.style.s32Medium
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {
            BaseText(
                text = waiterDetails.firstName + " " + waiterDetails.lastName,
                style = BaseTheme.style.s14Medium
            )

            BaseText(
                text = stringResource(Strings.reservation_waiter_role),
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                BaseText(
                    text = waiterDetails.rating.toCleanString()
                )
                Spacer(BaseTheme.dimens.dp4)

                Icon(
                    painter = painterResource(Drawables.icon_rating),
                    contentDescription = null,
                    tint = BaseTheme.palette.orange400,
                    modifier = Modifier.size(BaseTheme.dimens.dp12)
                )
            }
        }
    }
}
