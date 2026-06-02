package com.example.greentasty.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateNext: () -> Unit) {
    LaunchedEffect(key1 = true) {
        delay(2000L)
        onNavigateNext()
    }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(BaseTheme.palette.neutral0),

    ) {

        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = BaseTheme.style.span40BoldGreen
                ){
                    append(stringResource(Strings.green))
                    append(" ")
                }


                withStyle(
                    style = BaseTheme.style.span40BoldBlack
                ){
                    append(stringResource(Strings.amp))
                    append(" ")

                    append(stringResource(Strings.tasty))
                }


            }
        )

        Spacer(BaseTheme.dimens.dp16)

        Icon(
            painter = painterResource(id = Drawables.logo),
            contentDescription = "App Logo",
            modifier = Modifier.size(BaseTheme.dimens.splash_logo)
        )
    }
}
