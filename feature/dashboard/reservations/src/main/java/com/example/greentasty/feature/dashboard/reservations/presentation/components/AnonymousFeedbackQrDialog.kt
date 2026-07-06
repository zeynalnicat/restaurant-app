package com.example.greentasty.feature.dashboard.reservations.presentation.components

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseDialog
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun AnonymousFeedbackQrDialog(
    qrBitmap: ImageBitmap?,
    onDismiss: () -> Unit,
) {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp

    val qrContainerSize =
        (screenWidth * 0.65f).coerceIn(BaseTheme.dimens.dp240, BaseTheme.dimens.dp340)

    BaseDialog(onDismiss = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = BaseTheme.dimens.dp400)
                .padding(BaseTheme.dimens.dp24),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(qrContainerSize)
                    .background(
                        color = BaseTheme.palette.green400,
                        shape = RoundedCornerShape(BaseTheme.dimens.dp16)
                    )
                    .padding(BaseTheme.dimens.dp16),
                contentAlignment = Alignment.Center
            ) {
                if (qrBitmap != null) {
                    Image(
                        bitmap = qrBitmap,
                        contentDescription = "Feedback QR code",
                        modifier = Modifier
                            .fillMaxSize()
                            .aspectRatio(1f)
                    )
                } else {
                    CircularProgressIndicator(
                        color = BaseTheme.palette.neutral600
                    )
                }
            }

            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp24))

            BaseText(
                text = stringResource(Strings.anonymous_feedback_qr_title),
                style = BaseTheme.style.s20SemiBold,
                color = BaseTheme.palette.neutral950,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp8))

            BaseText(
                text = stringResource(Strings.anonymous_feedback_qr_subtitle),
                style = BaseTheme.style.s14Regular,
                color = BaseTheme.palette.neutral600,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp16)
            )
        }
    }
}
