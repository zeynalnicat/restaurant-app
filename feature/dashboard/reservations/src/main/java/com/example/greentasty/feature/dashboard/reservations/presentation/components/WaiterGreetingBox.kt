package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun WaiterGreetingBox(
    modifier: Modifier = Modifier,
    name: String,
    role: String,
    onNewReservationClick: () -> Unit
) {
    val initials = name
        .split(" ")
        .take(2)
        .mapNotNull { it.firstOrNull()?.uppercaseChar() }
        .joinToString("")

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12)
    ) {
        Box(
            modifier = Modifier
                .size(BaseTheme.dimens.dp40)
                .background(BaseTheme.palette.green500, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                style = BaseTheme.style.s14SemiBold,
                color = BaseTheme.palette.neutral0
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
            ) {
                Text(
                    text = stringResource(Strings.reservation_waiter_greeting, name),
                    style = BaseTheme.style.s16SemiBold,
                    color = BaseTheme.palette.neutral900
                )
                Text(
                    text = role,
                    style = BaseTheme.style.s14Regular,
                    color = BaseTheme.palette.neutral400
                )
            }
        }

        BaseButton(
            text = stringResource(Strings.reservation_new_button),
            onClick = onNewReservationClick,
            style = ButtonStyle.Secondary,
            height = BaseTheme.dimens.dp36,
            contentPadding = PaddingValues(horizontal = BaseTheme.dimens.dp16),
            shape = RoundedCornerShape(BaseTheme.dimens.dp24)
        )
    }
}

@DefaultPreview
@Composable
private fun WaiterGreetingBoxPreview() {
    WaiterGreetingBox(
        name = "Joe Hilton",
        role = "Waiter",
        onNewReservationClick = {}
    )
}
