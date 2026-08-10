package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.greentasty.uikit.foundation.theme.LocalPalette
import org.junit.Rule
import org.junit.Test

class LoginContentScreenshotTest {

    @get:Rule
    val paparazzi = Paparazzi(deviceConfig = DeviceConfig.PIXEL_5)

    // Wrap with explicit light-theme palette so screenshots are deterministic
    // regardless of the host machine's system dark-mode setting.
    private fun snapshot(content: @Composable () -> Unit) {
        paparazzi.snapshot {
            CompositionLocalProvider(LocalPalette provides BaseTheme.light.palette) {
                content()
            }
        }
    }

    @Test
    fun state_empty() {
        snapshot {
            LoginContent(state = LoginContract.State())
        }
    }

    @Test
    fun state_validInput_buttonEnabled() {
        snapshot {
            LoginContent(
                state = LoginContract.State(
                    email = "user@example.com",
                    password = "Password1!"
                )
            )
        }
    }

    @Test
    fun state_emailFormatError() {
        snapshot {
            LoginContent(
                state = LoginContract.State(
                    email = "not-an-email",
                    password = "Password1!",
                    emailFieldError = AppErrors.INVALID_EMAIL
                )
            )
        }
    }

    @Test
    fun state_passwordFieldError() {
        snapshot {
            LoginContent(
                state = LoginContract.State(
                    email = "user@example.com",
                    password = "weak",
                    passwordFieldError = AppErrors.INVALID_PASSWORD
                )
            )
        }
    }

    @Test
    fun state_loading() {
        snapshot {
            LoginContent(
                state = LoginContract.State(
                    email = "user@example.com",
                    password = "Password1!",
                    isLoading = true
                )
            )
        }
    }

    @Test
    fun state_errorBanner() {
        snapshot {
            LoginContent(
                state = LoginContract.State(
                    errorMessage = UiText.DynamicString("Your account has been locked.")
                )
            )
        }
    }

    // Dark-mode variant of the valid-input state to cover both themes.
    @Test
    fun state_validInput_darkTheme() {
        paparazzi.snapshot {
            CompositionLocalProvider(LocalPalette provides BaseTheme.dark.palette) {
                LoginContent(
                    state = LoginContract.State(
                        email = "user@example.com",
                        password = "Password1!"
                    )
                )
            }
        }
    }
}
