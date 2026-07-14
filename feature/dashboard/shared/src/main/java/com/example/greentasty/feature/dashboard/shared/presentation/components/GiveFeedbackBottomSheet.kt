package com.example.greentasty.feature.dashboard.shared.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.presentation.FeedbackContract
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
    state: FeedbackContract.State,
    postIntent: (FeedbackContract.Intent) -> Unit,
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
        onDismissRequest = { postIntent(FeedbackContract.Intent.ClearFeedback) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BaseTheme.dimens.dp16)
        ) {
            BaseIconButton(
                modifier = Modifier.align(Alignment.End),
                iconRes = Drawables.icon_cancel,
                color = BaseTheme.palette.neutral900,
                onClick = { postIntent(FeedbackContract.Intent.ClearFeedback) }
            )

            BaseText(
                text = if (state.isUpdateMode) stringResource(Strings.reservation_update_feedback) else
                    stringResource(Strings.reservations_feedback_title),
                style = BaseTheme.style.s20Medium,
            )

            BaseText(
                text = stringResource(Strings.reservations_feedback_subtitle),
            )

            if (state.selectedFeedbackTab == FeedbackType.SERVICE_QUALITY) {
                Spacer(BaseTheme.dimens.dp16)
                FeedbackWaiterDetail(waiterDetails = state.waiterDetails)
            }

            Spacer(BaseTheme.dimens.dp16)

            BaseTabView(
                tabs = FeedbackType.entries.map { stringResource(it.title) },
                selectedIndex = state.selectedFeedbackTab.ordinal,
                onTabSelected = {
                    scope.launch { pagerState.animateScrollToPage(it) }
                    postIntent(FeedbackContract.Intent.FeedbackTypeChanged(FeedbackType.entries[it]))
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
                    0 -> FeedbackPageContent(
                        comment = state.serviceComment,
                        ratingScore = state.serviceRating.toInt(),
                        isUpdateFeedback = state.isUpdateMode,
                        suggestions = state.suggestions,
                        onChangeComment = {
                            postIntent(
                                FeedbackContract.Intent.FeedbackCommentChanged(
                                    it,
                                    aboutServiceQuality = true
                                )
                            )
                        },
                        onSubmitFeedback = {
                            if (state.isUpdateMode) postIntent(FeedbackContract.Intent.UpdateFeedback)
                            else postIntent(FeedbackContract.Intent.SubmitFeedback)
                        },
                        onRateChanged = {
                            postIntent(
                                FeedbackContract.Intent.RateQuality(
                                    it.toDouble(),
                                    aboutServiceQuality = true
                                )
                            )
                        },
                        onAcceptSuggestion = { suggestion ->
                            postIntent(FeedbackContract.Intent.AcceptSuggestion(suggestion, aboutServiceQuality = true))
                        },
                        onDismissSuggestion = {
                            postIntent(FeedbackContract.Intent.DismissSuggestion)
                        }
                    )

                    1 -> FeedbackPageContent(
                        comment = state.cuisineComment,
                        ratingScore = state.cuisineRating.toInt(),
                        isUpdateFeedback = state.isUpdateMode,
                        suggestions = state.suggestions,
                        onChangeComment = {
                            postIntent(
                                FeedbackContract.Intent.FeedbackCommentChanged(
                                    it,
                                    aboutServiceQuality = false
                                )
                            )
                        },
                        onSubmitFeedback = {
                            if (state.isUpdateMode) postIntent(FeedbackContract.Intent.UpdateFeedback)
                            else postIntent(FeedbackContract.Intent.SubmitFeedback)
                        },
                        onRateChanged = {
                            postIntent(
                                FeedbackContract.Intent.RateQuality(
                                    it.toDouble(),
                                    aboutServiceQuality = false
                                )
                            )
                        },
                        onAcceptSuggestion = { suggestion ->
                            postIntent(FeedbackContract.Intent.AcceptSuggestion(suggestion, aboutServiceQuality = false))
                        },
                        onDismissSuggestion = {
                            postIntent(FeedbackContract.Intent.DismissSuggestion)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun FeedbackPageContent(
    comment: String,
    ratingScore: Int = 2,
    isUpdateFeedback: Boolean,
    suggestions: List<String> = emptyList(),
    onChangeComment: (String) -> Unit,
    onSubmitFeedback: () -> Unit,
    onRateChanged: (Int) -> Unit,
    onAcceptSuggestion: (String) -> Unit = {},
    onDismissSuggestion: () -> Unit = {},
) {
    val focusManager = LocalFocusManager.current
    val hasSuggestion = suggestions.isNotEmpty()
    val firstSuggestion = suggestions.firstOrNull()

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
                        tint = if (star <= ratingScore) BaseTheme.palette.orange400 else BaseTheme.palette.neutral200,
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
            label = "",
            showErrorBorder = hasSuggestion
        )

        if (firstSuggestion != null) {
            Spacer(BaseTheme.dimens.dp8)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(Drawables.icon_check),
                    contentDescription = null,
                    tint = BaseTheme.palette.green200,
                    modifier = Modifier
                        .clickable {
                            onAcceptSuggestion(firstSuggestion)
                            focusManager.clearFocus()
                        }
                )
                Spacer(BaseTheme.dimens.dp8)
                Icon(
                    painter = painterResource(Drawables.icon_cancel),
                    contentDescription = null,
                    tint = BaseTheme.palette.neutral400,
                    modifier = Modifier
                        .size(BaseTheme.dimens.dp12)
                        .clickable { onDismissSuggestion() }
                )
                Spacer(BaseTheme.dimens.dp8)
                BaseText(
                    text = "\"$firstSuggestion\"",
                    style = BaseTheme.style.s14Regular,
                    color = BaseTheme.palette.neutral600,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(height = BaseTheme.dimens.dp12)

        BaseButton(
            text = stringResource(if (!isUpdateFeedback) Strings.reservation_submit_feedback else Strings.reservation_update_feedback),
            onClick = onSubmitFeedback,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
