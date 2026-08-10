package com.example.greentasty.feature.dashboard.profile.presentation.components

import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.rememberImagePicker
import com.example.greentasty.core.common.util.base64ToUri
import com.example.greentasty.core.common.util.uriToBase64
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.ProfileAvatar
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import kotlinx.coroutines.launch


@Composable
fun AccountInfoSection(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {


    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var base64Result by remember { mutableStateOf<String?>(null) }

    val pickImage = rememberImagePicker { uri ->
        if (uri != null) {
            coroutineScope.launch {
                val encodedString = uriToBase64(context, uri)
                base64Result = encodedString
                postIntent(ProfileContract.Intent.ChangeProfileImg(encodedString ?: ""))

            }
        }
    }

    val profileUri by remember(state.newProfileUri) {
        mutableStateOf<Uri?>(null)
    }.also { uriState ->
        LaunchedEffect(state.newProfileUri) {
            uriState.value = state.newProfileUri?.let {
                base64ToUri(context, it)
            }
        }
    }


    CardContainer(
        modifier = Modifier.fillMaxWidth(),
        horizontal = Alignment.CenterHorizontally
    ) {

        Column(
            modifier = Modifier.clickable(
                onClick = {
                    pickImage()
                }
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp20)
        ) {
            ProfileAvatar(
                fullName = state.profile.fulName,
                uri = profileUri?.path ?: state.profile.profileUri,
                size = BaseTheme.dimens.dp96,
                textStyle = BaseTheme.style.s36Medium
            )

            BaseText(
                text = stringResource(Strings.profile_upload_photo),
                style = BaseTheme.style.s14Medium.copy(
                    textDecoration = TextDecoration.Underline,
                    lineHeight = BaseTheme.dimens.sp24
                )
            )
        }

        Spacer(BaseTheme.dimens.dp12)


        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                BaseText(
                    modifier = Modifier.align(Alignment.Start),
                    text = state.profile.fulName,
                    style = BaseTheme.style.s14Medium
                )

                BaseText(
                    modifier = Modifier.align(Alignment.Start),
                    text = state.profile.email,
                    style = BaseTheme.style.s14Regular
                )

            }

            androidx.compose.foundation.layout.Spacer(Modifier.weight(1f))


            BaseText(
                text = state.profile.accountRole.title,
                style = BaseTheme.style.s14Medium,
                color = BaseTheme.palette.green200

            )
        }


        Spacer(BaseTheme.dimens.dp12)

        BaseTextField(
            value = state.newFirstName,
            onValueChange = {
                postIntent(ProfileContract.Intent.FirstNameChanged(it))
            },
            error = state.firstNameError.ifEmpty { null },
            errorTestTag = "firstNameFieldError",
            label = stringResource(Strings.auth_register_first_name_label),
            subLabel = stringResource(Strings.profile_first_name_example),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("firstNameField")
        )

        Spacer(BaseTheme.dimens.dp8)

        BaseTextField(
            value = state.newLastName,
            onValueChange = {
                postIntent(ProfileContract.Intent.LastNameChanged(it))
            },
            error = state.lastNameError.ifEmpty { null },
            errorTestTag = "lastNameFieldError",
            label = stringResource(Strings.auth_register_last_name_label),
            subLabel = stringResource(Strings.profile_last_name_example),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("lastNameField")
        )

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            text = stringResource(Strings.profile_save_changes),
            onClick = {
                postIntent(ProfileContract.Intent.SaveProfile)
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("saveProfileButton")
        )


    }
}