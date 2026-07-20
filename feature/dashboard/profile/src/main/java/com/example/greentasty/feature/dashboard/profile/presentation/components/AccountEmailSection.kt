package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.greentasty.feature.dashboard.profile.presentation.ChangeEmailStep
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import com.example.greentasty.uikit.components.CardContainer


@Composable
fun AccountEmailSection(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit

) {


    CardContainer(
        modifier = Modifier.fillMaxWidth()
    ) {
        when (state.step) {
            ChangeEmailStep.EnterEmail -> {
                EnterEmailSection(state, postIntent)
            }

            ChangeEmailStep.EnterCode -> {
                VerifyEmailSection(state, postIntent)
            }
        }
    }
}


