package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performClick
import com.example.greentasty.core.common.UiText
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class AccountInfoSectionTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — first and last name text fields are visible
    @Test
    fun firstAndLastNameFields_areDisplayed() {
        setContent()

        composeTestRule.onNodeWithTag("firstNameField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("lastNameField").assertIsDisplayed()
    }

    // 2 — typing in the first-name field fires FirstNameChanged
    @Test
    fun postIntent_firstNameChanged_whenFirstNameFieldReceivesInput() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("firstNameField").performTextInput("Alice")

        assertTrue(
            captured.any { it is ProfileContract.Intent.FirstNameChanged && it.firstName == "Alice" }
        )
    }

    // 3 — typing in the last-name field fires LastNameChanged
    @Test
    fun postIntent_lastNameChanged_whenLastNameFieldReceivesInput() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("lastNameField").performTextInput("Smith")

        assertTrue(
            captured.any { it is ProfileContract.Intent.LastNameChanged && it.lastName == "Smith" }
        )
    }

    // 4 — first-name validation error in state → error node visible
    @Test
    fun firstNameFieldError_isDisplayed_whenFirstNameErrorIsSet() {
        setContent(
            state = ProfileContract.State(
                firstNameError = UiText.DynamicString("Name must contain only letters")
            )
        )

        composeTestRule
            .onNodeWithTag("firstNameFieldError")
            .assertIsDisplayed()
    }

    // 5 — tapping Save Changes fires SaveProfile intent
    @Test
    fun postIntent_saveProfile_isCalled_whenSaveButtonClicked() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule.onNodeWithTag("saveProfileButton").performClick()

        assertTrue(captured.any { it is ProfileContract.Intent.SaveProfile })
    }

    // — helpers —

    private fun setContent(
        state: ProfileContract.State = ProfileContract.State(),
        postIntent: (ProfileContract.Intent) -> Unit = {}
    ) {
        composeTestRule.setContent {
            AccountInfoSection(state = state, postIntent = postIntent)
        }
    }
}
