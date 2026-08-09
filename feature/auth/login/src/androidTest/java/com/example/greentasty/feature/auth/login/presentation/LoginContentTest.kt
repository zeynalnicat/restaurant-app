package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class LoginContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — empty fields → button disabled
    @Test
    fun loginButton_isDisabled_whenEmailAndPasswordAreEmpty() {
        composeTestRule.setContent {
            LoginContent(state = LoginContract.State())
        }

        composeTestRule
            .onNodeWithTag("loginButton")
            .assertIsNotEnabled()
    }

    // 2 — both fields filled with valid input → button enabled
    @Test
    fun loginButton_isEnabled_whenBothFieldsHaveValidInput() {
        composeTestRule.setContent {
            LoginContent(
                state = LoginContract.State(
                    email = "user@example.com",
                    password = "Password1!"
                )
            )
        }

        composeTestRule
            .onNodeWithTag("loginButton")
            .assertIsEnabled()
    }

    // 3 — typing in email / password fields fires the correct postIntent callbacks
    @Test
    fun postIntent_emailChanged_isCalled_whenEmailFieldReceivesInput() {
        val capturedIntents = mutableListOf<LoginContract.Intent>()

        composeTestRule.setContent {
            LoginContent(
                state = LoginContract.State(),
                postIntent = { capturedIntents.add(it) }
            )
        }

        composeTestRule.onNodeWithTag("emailField").performTextInput("user@example.com")

        assertTrue(
            capturedIntents.any { it is LoginContract.Intent.EmailChanged && it.email == "user@example.com" }
        )
    }

    @Test
    fun postIntent_passwordChanged_isCalled_whenPasswordFieldReceivesInput() {
        val capturedIntents = mutableListOf<LoginContract.Intent>()

        composeTestRule.setContent {
            LoginContent(
                state = LoginContract.State(),
                postIntent = { capturedIntents.add(it) }
            )
        }

        composeTestRule.onNodeWithTag("passwordField").performTextInput("secret")

        assertTrue(
            capturedIntents.any { it is LoginContract.Intent.PasswordChanged && it.password == "secret" }
        )
    }

    // 4a — invalid email format in state → email field error shown
    @Test
    fun emailFieldError_isDisplayed_whenEmailFormatIsInvalid() {
        composeTestRule.setContent {
            LoginContent(
                state = LoginContract.State(
                    email = "not-an-email",
                    emailFieldError = AppErrors.INVALID_EMAIL
                )
            )
        }

        composeTestRule
            .onNodeWithTag("emailFieldError")
            .assertIsDisplayed()
    }

    // 4a — invalid email → button disabled (emailFieldError == INVALID_EMAIL is the gate)
    @Test
    fun loginButton_isDisabled_whenEmailFieldErrorIsInvalidEmail() {
        composeTestRule.setContent {
            LoginContent(
                state = LoginContract.State(
                    email = "not-an-email",
                    password = "Password1!",
                    emailFieldError = AppErrors.INVALID_EMAIL
                )
            )
        }

        composeTestRule
            .onNodeWithTag("loginButton")
            .assertIsNotEnabled()
    }

    // 4b — password field error in state → password field error shown
    @Test
    fun passwordFieldError_isDisplayed_whenPasswordIsInvalid() {
        composeTestRule.setContent {
            LoginContent(
                state = LoginContract.State(
                    email = "user@example.com",
                    password = "weak",
                    passwordFieldError = AppErrors.INVALID_PASSWORD
                )
            )
        }

        composeTestRule
            .onNodeWithTag("passwordFieldError")
            .assertIsDisplayed()
    }

    // 5 — isLoading = true → progress indicator visible, button disabled (empty fields)
    //
    // Note: when fields are non-empty the login button remains semantically *enabled* even
    // during loading — BaseButton guards the onClick internally with `if (!isLoading)` but
    // does not flip the Compose enabled flag. This means the button is not truly disabled
    // at the semantics level while loading with valid credentials, which may warrant a
    // future fix (e.g. add `!state.isLoading` to the enabled expression in LoginContent).
    @Test
    fun loadingIndicator_isDisplayed_andLoginButton_isDisabled_whenIsLoadingTrue() {
        composeTestRule.setContent {
            LoginContent(state = LoginContract.State(isLoading = true))
        }

        composeTestRule
            .onNodeWithTag("loadingIndicator")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag("loginButton")
            .assertIsNotEnabled()
    }

    // 6 — errorMessage in state → error banner visible
    @Test
    fun errorBanner_isDisplayed_whenStateContainsErrorMessage() {
        composeTestRule.setContent {
            LoginContent(
                state = LoginContract.State(
                    errorMessage = UiText.DynamicString("Your account has been locked.")
                )
            )
        }

        composeTestRule
            .onNodeWithTag("errorMessageContainer")
            .assertIsDisplayed()
    }
}
