package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.greentasty.core.common.UiText
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class AccountPasswordSectionTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — all three password fields are visible
    @Test
    fun allThreePasswordFields_areDisplayed() {
        setContent()

        composeTestRule.onNodeWithTag("oldPasswordField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("newPasswordField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("confirmPasswordField").assertIsDisplayed()
    }

    // 2 — typing in the old-password field fires OldPasswordChanged
    @Test
    fun postIntent_oldPasswordChanged_whenOldPasswordFieldReceivesInput() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("oldPasswordField").performTextInput("OldPass1!")

        assertTrue(
            captured.any { it is ProfileContract.Intent.OldPasswordChanged && it.password == "OldPass1!" }
        )
    }

    // 3 — non-empty errorMessage in state → error banner is visible
    @Test
    fun errorBanner_isDisplayed_whenErrorMessageIsSet() {
        setContent(
            state = ProfileContract.State(
                errorMessage = UiText.DynamicString("Incorrect current password")
            )
        )

        composeTestRule
            .onNodeWithTag("passwordErrorMessage")
            .assertIsDisplayed()
    }

    // 4 — tapping Save Changes fires SavePassword intent
    @Test
    fun postIntent_savePassword_isCalled_whenSaveButtonClicked() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("savePasswordButton").performClick()

        assertTrue(captured.any { it is ProfileContract.Intent.SavePassword })
    }

    // — helpers —

    private fun setContent(
        state: ProfileContract.State = ProfileContract.State(),
        postIntent: (ProfileContract.Intent) -> Unit = {}
    ) {
        composeTestRule.setContent {
            AccountPasswordSection(state = state, postIntent = postIntent)
        }
    }
}
