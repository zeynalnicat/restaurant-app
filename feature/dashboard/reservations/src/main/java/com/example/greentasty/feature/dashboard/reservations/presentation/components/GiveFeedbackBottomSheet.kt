package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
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
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GiveFeedbackBottomSheet(
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit,
    sheetState: SheetState,
) {

    val scope = rememberCoroutineScope()

    val pagerState = rememberPagerState(
        initialPage = 0,
        initialPageOffsetFraction = 0f,
        pageCount = { FeedbackType.entries.size }
    )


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
                text = if (state.updateFeedback) stringResource(Strings.reservation_update_feedback) else
                    stringResource(Strings.reservations_feedback_title),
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
                tabs = FeedbackType.entries.map { stringResource(it.title) },
                selectedIndex = state.selectedFeedbackTab.ordinal,
                onTabSelected = {
                    scope.launch {
                        pagerState.animateScrollToPage(it)
                    }
                    postIntent(ReservationsContract.Intent.FeedbackTypeChanged(FeedbackType.entries[it]))

                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(BaseTheme.dimens.dp16)

            HorizontalPager(
                userScrollEnabled = false,
                modifier = Modifier.fillMaxWidth(),
                state = pagerState
            ) { index ->

                when (index) {
                    0 -> {
                        FeedbackPageContent(
                            comment = state.serviceComment,
                            onChangeComment = {
                                postIntent(
                                    ReservationsContract.Intent.FeedbackCommentChanged(
                                        it,
                                        aboutServiceQuality = true
                                    )
                                )
                            },
                            ratingScore = state.serviceRating.toInt(),
                            isUpdateFeedback = state.updateFeedback,
                            onSubmitFeedback = {
                                if (state.updateFeedback) {
                                    postIntent(ReservationsContract.Intent.UpdateFeedback)
                                } else {
                                    postIntent(
                                        ReservationsContract.Intent.SubmitFeedback
                                    )
                                }


                            },
                            onRateChanged = {
                                postIntent(
                                    ReservationsContract.Intent.RateQuality(
                                        it.toDouble(),
                                        aboutServiceQuality = true
                                    )
                                )
                            }

                        )

                    }

                    1 -> {
                        FeedbackPageContent(
                            comment = state.cuisineComment,
                            onChangeComment = {
                                postIntent(
                                    ReservationsContract.Intent.FeedbackCommentChanged(
                                        it,
                                        aboutServiceQuality = false
                                    )
                                )
                            },
                            ratingScore = state.cuisineRating.toInt(),
                            isUpdateFeedback = state.updateFeedback,
                            onSubmitFeedback = {
                                if (state.updateFeedback) {
                                    postIntent(ReservationsContract.Intent.UpdateFeedback)
                                } else {
                                    postIntent(
                                        ReservationsContract.Intent.SubmitFeedback
                                    )
                                }

                            },
                            onRateChanged = {
                                postIntent(
                                    ReservationsContract.Intent.RateQuality(
                                        it.toDouble(),
                                        aboutServiceQuality = false
                                    )
                                )
                            }

                        )
                    }
                }
            }


        }


    }

}


@Composable
private fun FeedbackPageContent(
    comment: String,
    ratingScore: Int = 2,
    onChangeComment: (String) -> Unit,
    isUpdateFeedback: Boolean,
    onSubmitFeedback: () -> Unit,
    onRateChanged: (Int) -> Unit,

    ) {

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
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
                            .clickable { onRateChanged(star) }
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
            value = comment,
            onValueChange = onChangeComment,
            placeholder = stringResource(Strings.common_add_comments),
            modifier = Modifier
                .fillMaxWidth()
                .height(BaseTheme.dimens.dp100),
            label = ""
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp12))

        BaseButton(
            text = stringResource(if (!isUpdateFeedback) Strings.reservation_submit_feedback else Strings.reservation_update_feedback),
            onClick = {
                onSubmitFeedback()
            },
            modifier = Modifier.fillMaxWidth()
        )
    }

}