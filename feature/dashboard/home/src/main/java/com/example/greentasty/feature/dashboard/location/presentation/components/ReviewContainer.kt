package com.example.greentasty.feature.dashboard.location.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.greentasty.feature.dashboard.shared.domain.ReviewModel
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.ProfileAvatar
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.modifier.shimmer
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun ReviewContainer(review: ReviewModel,isLoading: Boolean = false) {

    CardContainer(
        vertical = Arrangement.spacedBy(BaseTheme.dimens.dp16),
        modifier = Modifier.fillMaxWidth().shimmer(
            isLoading
        ),
        contentPadding = PaddingValues(BaseTheme.dimens.dp16)
    ) {

        if(isLoading) {
            Spacer(BaseTheme.dimens.dp60)
            return@CardContainer
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12)
            ) {

                ProfileAvatar(
                    fullName = review.reviewerName,
                    uri = review.reviewerImageUrl,
                    size = BaseTheme.dimens.dp40

                )

                Column(
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.Start

                ) {

                    BaseText(
                        text = review.reviewerName,
                        style = BaseTheme.style.s14Medium
                    )

                    BaseText(
                        text = review.date,
                        style = BaseTheme.style.s12Light,
                        color = BaseTheme.palette.neutral400
                    )


                }

            }

            Row(
                modifier = Modifier.align(Alignment.Top),
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp2)
            ) {
                repeat(review.rating.toInt()) {
                    Image(
                        painter = painterResource(Drawables.icon_rating),
                        contentDescription = ""
                    )
                }
            }



        }

        BaseText(
            text = review.description,
            style = BaseTheme.style.s12Regular,
        )

    }

}

@DefaultPreview
@Composable
private fun ReviewContainerPreview() {
    ReviewContainer(
        review = ReviewModel.mock.copy(reviewerImageUrl = "")
    )
}
