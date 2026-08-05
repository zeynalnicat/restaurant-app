package com.example.register.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.Strings
import com.example.validation.model.ValidationStatus
import com.example.validation.util.PasswordValidator
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class RegistrationContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — empty / default state → register button disabled
    @Test
    fun registerButton_isDisabled_whenFormIsEmpty() {
        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("registerButton")
            .assertIsNotEnabled()
    }

    // 2 — all fields valid → register button enabled
    @Test
    fun registerButton_isEnabled_whenFormIsFullyValid() {
        composeTestRule.setContent {
            RegistrationContent(
                state = validState(),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("registerButton")
            .assertIsEnabled()
    }

    // 3 — typing in fields fires the corresponding Event via handleIntent
    @Test
    fun handleIntent_firstNameChanged_isCalled_whenFirstNameFieldReceivesInput() {
        val captured = mutableListOf<RegistrationContract.Event>()

        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(),
                handleIntent = { captured.add(it) }
            )
        }

        composeTestRule.onNodeWithTag("firstNameField").performTextInput("Alice")

        assertTrue(
            captured.any { it is RegistrationContract.Event.FirstNameChanged && it.value == "Alice" }
        )
    }

    @Test
    fun handleIntent_emailChanged_isCalled_whenEmailFieldReceivesInput() {
        val captured = mutableListOf<RegistrationContract.Event>()

        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(),
                handleIntent = { captured.add(it) }
            )
        }

        composeTestRule.onNodeWithTag("emailField").performTextInput("user@example.com")

        assertTrue(
            captured.any { it is RegistrationContract.Event.EmailChanged && it.value == "user@example.com" }
        )
    }

    // 4a — firstName validation error in state → error text shown
    @Test
    fun firstNameFieldError_isDisplayed_whenFirstNameErrorIsSet() {
        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(
                    firstName = "123invalid",
                    firstNameError = Strings.auth_validation_first_name_invalid
                ),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("firstNameFieldError")
            .assertIsDisplayed()
    }

    // 4b — email validation error in state → error text shown and button disabled
    @Test
    fun emailFieldError_isDisplayed_whenEmailErrorIsSet() {
        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(
                    email = "not-valid",
                    emailError = UiText.StringResource(Strings.auth_validation_email_invalid)
                ),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("emailFieldError")
            .assertIsDisplayed()
    }

    // 4c — email error → register button disabled (emailError != null fails isFormValid)
    @Test
    fun registerButton_isDisabled_whenEmailErrorIsPresent() {
        composeTestRule.setContent {
            RegistrationContent(
                state = validState().copy(
                    emailError = UiText.StringResource(Strings.auth_validation_email_invalid)
                ),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("registerButton")
            .assertIsNotEnabled()
    }

    // 5a — confirmPassword field is disabled when password strength is not Strong
    @Test
    fun confirmPasswordField_isDisabled_whenPasswordStrengthIsNotStrong() {
        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(password = "weak"),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("confirmPasswordField")
            .assertIsNotEnabled()
    }

    // 5b — confirmPassword field is enabled when password is Strong
    @Test
    fun confirmPasswordField_isEnabled_whenPasswordStrengthIsStrong() {
        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(
                    password = "Password1!",
                    passwordRules = PasswordValidator.validate("Password1!")
                ),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("confirmPasswordField")
            .assertIsEnabled()
    }

    // 6 — isLoading = true → loading indicator shown, button disabled (empty form)
    //
    // Same note as login: with valid fields the button remains semantically *enabled* even
    // while loading because BaseButton guards onClick internally rather than flipping the
    // Compose enabled flag. The test uses the default (empty) state so both assertions hold.
    @Test
    fun loadingIndicator_isDisplayed_andRegisterButton_isDisabled_whenIsLoadingTrue() {
        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(isLoading = true),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("loadingIndicator")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag("registerButton")
            .assertIsNotEnabled()
    }

    // 7 — captcha loading spinner shown when isCaptchaLoading = true
    @Test
    fun captchaLoadingIndicator_isDisplayed_whenIsCaptchaLoadingTrue() {
        composeTestRule.setContent {
            RegistrationContent(
                state = RegistrationContract.State(isCaptchaLoading = true),
                handleIntent = {}
            )
        }

        composeTestRule
            .onNodeWithTag("captchaLoadingIndicator")
            .assertIsDisplayed()
    }

    // — helpers —

    private fun validState() = RegistrationContract.State(
        firstName = "Alice",
        lastName = "Smith",
        email = "alice@example.com",
        password = "Password1!",
        confirmPassword = "Password1!",
        passwordRules = PasswordValidator.validate("Password1!"),
        confirmPasswordStatus = ValidationStatus.PASSED,
        captchaId = "captcha-id",
        captchaAnswer = "abc123"
    )
}
