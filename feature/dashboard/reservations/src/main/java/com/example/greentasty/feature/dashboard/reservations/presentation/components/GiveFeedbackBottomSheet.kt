package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseBottomSheet
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.components.base.BaseTabView
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GiveFeedbackBottomSheet(
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit,
    sheetState: SheetState,
) {

    var ratingScore by rememberSaveable { mutableIntStateOf(4) }


    BaseBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {
            postIntent(ReservationsContract.Intent.ClearSelectedReservation(state.selectedReservationId))
        }
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = BaseTheme.dimens.dp16,
                )
        ) {
            BaseIconButton(
                modifier = Modifier.align(Alignment.End),
                iconRes = Drawables.icon_cancel,
                color = BaseTheme.palette.neutral900,
                onClick = {
                    postIntent(ReservationsContract.Intent.ClearSelectedReservation(state.selectedReservationId))
                }
            )

            BaseText(
                text = stringResource(Strings.reservations_feedback_title),
                style = BaseTheme.style.s20Medium,

                )

            BaseText(
                text = stringResource(Strings.reservations_feedback_subtitle),
            )

            if (state.selectedFeedbackTab == FeedbackType.SERVICE_QUALITY) {
                Spacer(BaseTheme.dimens.dp16)
                FeedbackWaiterDetail(
                    waiterDetails = state.reservationWaiterDetail,
                )
            }

            Spacer(BaseTheme.dimens.dp16)

            BaseTabView(
                tabs = FeedbackType.entries.map { it.title },
                selectedIndex = state.selectedFeedbackTab.ordinal,
                onTabSelected = {
                    if(!state.updateFeedback){
                        postIntent(ReservationsContract.Intent.FeedbackTypeChanged(FeedbackType.entries[it]))
                    }

                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(BaseTheme.dimens.dp16)

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row {
                    (1..5).forEach { star ->
                        Icon(
                            painter = painterResource(Drawables.icon_rating),
                            contentDescription = null,
                            tint = if (star <= ratingScore)
                                BaseTheme.palette.orange400 else BaseTheme.palette.neutral200,
                            modifier = Modifier
                                .size(BaseTheme.dimens.dp24)
                                .clickable { ratingScore = star }
                        )

                        Spacer(BaseTheme.dimens.dp4)
                    }
                }
                BaseText(
                    text = stringResource(Strings.reservation_rating, ratingScore),
                    style = BaseTheme.style.s16Medium,
                    color = BaseTheme.palette.neutral900
                )
            }


            BaseTextField(
                value = state.comment,
                onValueChange = { postIntent(ReservationsContract.Intent.FeedbackCommentChanged(it)) },
                placeholder = stringResource(Strings.common_add_comments),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(BaseTheme.dimens.dp100),
                label = ""
            )

            Spacer(BaseTheme.dimens.dp12)

            BaseButton(
                text = stringResource(if(!state.updateFeedback) Strings.reservation_submit_feedback else Strings.reservation_update_feedback),
                onClick = {
                    if(!state.updateFeedback){
                        postIntent(ReservationsContract.Intent.SubmitFeedback(ratingScore.toDouble()))
                    }else{
                        postIntent(ReservationsContract.Intent.UpdateFeedback(ratingScore.toDouble()))
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }


    }

}