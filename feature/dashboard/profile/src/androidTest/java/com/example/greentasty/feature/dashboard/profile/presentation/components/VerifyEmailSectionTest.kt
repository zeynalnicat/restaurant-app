package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.greentasty.feature.dashboard.profile.presentation.ChangeEmailStep
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class VerifyEmailSectionTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — verification code field is visible
    @Test
    fun verificationCodeField_isDisplayed() {
        setContent()

        composeTestRule
            .onNodeWithTag("verificationCodeField")
            .assertIsDisplayed()
    }

    // 2 — resend countdown text is shown while timer is still running
    @Test
    fun resendCountdown_isDisplayed_whenResendTimerIsRunning() {
        setContent(state = ProfileContract.State(resendAfterSeconds = 45))

        composeTestRule
            .onNodeWithTag("resendCountdown")
            .assertIsDisplayed()
    }

    // 3 — resend countdown is gone once timer reaches zero
    @Test
    fun resendCountdown_doesNotExist_whenTimerIsZero() {
        setContent(state = ProfileContract.State(resendAfterSeconds = 0))

        composeTestRule
            .onNodeWithTag("resendCountdown")
            .assertDoesNotExist()
    }

    // 4 — tapping Save Changes fires SubmitEmailChange intent
    @Test
    fun postIntent_submitEmailChange_isCalled_whenSaveButtonClicked() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("saveEmailButton").performClick()

        assertTrue(captured.any { it is ProfileContract.Intent.SubmitEmailChange })
    }

    // 5 — tapping Back fires EnterStep(EnterEmail) intent
    @Test
    fun postIntent_enterStepEnterEmail_isCalled_whenBackButtonClicked() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("backButton").performClick()

        assertTrue(
            captured.any {
                it is ProfileContract.Intent.EnterStep && it.step is ChangeEmailStep.EnterEmail
            }
        )
    }

    // — helpers —

    private fun setContent(
        state: ProfileContract.State = ProfileContract.State(
            newEmail = "new@example.com",
            step = ChangeEmailStep.EnterCode
        ),
        postIntent: (ProfileContract.Intent) -> Unit = {}
    ) {
        composeTestRule.setContent {
            VerifyEmailSection(state = state, postIntent = postIntent)
        }
    }
}
