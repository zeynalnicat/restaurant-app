package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.greentasty.uikit.components.BaseTextField


@Composable
fun LoginContent(
    state: LoginContract.State,
    postIntent: (LoginContract.Event) -> Unit = {}
){

    Scaffold { padding->

        Column(
            modifier = Modifier.padding(padding)
        ) {
            BaseTextField(
                value = state.email,
                onValueChange = {
                    postIntent(LoginContract.Event.OnEmailChanged(it))
                },
                label = "Email",
                placeholder = "Enter your email"
            )
        }
    }

}