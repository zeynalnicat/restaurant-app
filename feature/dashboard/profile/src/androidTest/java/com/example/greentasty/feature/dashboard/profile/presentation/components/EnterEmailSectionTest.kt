package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class EnterEmailSectionTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — new email text field is visible
    @Test
    fun newEmailField_isDisplayed() {
        setContent()

        composeTestRule
            .onNodeWithTag("newEmailField")
            .assertIsDisplayed()
    }

    // 2 — send code button is visible
    @Test
    fun sendCodeButton_isDisplayed() {
        setContent()

        composeTestRule
            .onNodeWithTag("sendCodeButton")
            .assertIsDisplayed()
    }

    // 3 — typing in the email field fires ChangeEmail intent
    @Test
    fun postIntent_changeEmail_whenEmailFieldReceivesInput() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("newEmailField").performTextInput("new@example.com")

        assertTrue(
            captured.any { it is ProfileContract.Intent.ChangeEmail && it.email == "new@example.com" }
        )
    }

    // 4 — tapping Send Code fires RequestEmailChange intent
    @Test
    fun postIntent_requestEmailChange_isCalled_whenSendCodeButtonClicked() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("sendCodeButton").performClick()

        assertTrue(captured.any { it is ProfileContract.Intent.RequestEmailChange })
    }

    // — helpers —

    private fun setContent(
        state: ProfileContract.State = ProfileContract.State(),
        postIntent: (ProfileContract.Intent) -> Unit = {}
    ) {
        composeTestRule.setContent {
            EnterEmailSection(state = state, postIntent = postIntent)
        }
    }
}
