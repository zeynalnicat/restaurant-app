package com.example.greentasty.uikit.components.base

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseDialog(
    onDismiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {


    Dialog(
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = true
        ),
        onDismissRequest = onDismiss,
    ) {

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(BaseTheme.dimens.dp16),
            color = BaseTheme.palette.neutral100,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(BaseTheme.dimens.dp16)
            ) {
                content.invoke(this)
            }
        }


    }


}

@DefaultPreview
@Composable
private fun BaseDialogPreview() {

    BaseDialog(onDismiss = {}) {
        Text("Cancel")
    }

}
