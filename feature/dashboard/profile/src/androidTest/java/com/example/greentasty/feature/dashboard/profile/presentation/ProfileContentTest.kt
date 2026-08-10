package com.example.greentasty.feature.dashboard.profile.presentation

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.model.AccountInfo
import com.example.greentasty.core.common.model.AuthProvider
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class ProfileContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — sign-out button is always visible
    @Test
    fun signOutButton_isDisplayed() {
        setContent()

        composeTestRule
            .onNodeWithTag("signOutButton")
            .performScrollTo()
            .assertIsDisplayed()
    }

    // 2 — clicking sign-out fires SignOut intent
    @Test
    fun postIntent_signOut_isCalled_whenSignOutButtonClicked() {
        val captured = mutableListOf<ProfileContract.Intent>()

        setContent(postIntent = { captured.add(it) })

        composeTestRule
            .onNodeWithTag("signOutButton")
            .performScrollTo() // button at the bottom
            .performClick()

        assertTrue(captured.any { it is ProfileContract.Intent.SignOut })
    }

    // 3 — password section is visible for LOCAL auth users (default)
    @Test
    fun savePasswordButton_isDisplayed_forLocalAuthUser() {
        setContent(authProvider = AuthProvider.LOCAL)

        composeTestRule
            .onNodeWithTag("savePasswordButton")
            .performScrollTo()
            .assertIsDisplayed()
    }

    // 4 — email section is visible for LOCAL auth users (default)
    @Test
    fun sendCodeButton_isDisplayed_forLocalAuthUser() {
        setContent(authProvider = AuthProvider.LOCAL)

        composeTestRule
            .onNodeWithTag("sendCodeButton")
            .performScrollTo()
            .assertIsDisplayed()
    }

    // 5 — password section is hidden for Google auth users
    @Test
    fun savePasswordButton_doesNotExist_forGoogleAuthUser() {
        setContent(authProvider = AuthProvider.GOOGLE)

        composeTestRule
            .onNodeWithTag("savePasswordButton")
            .assertDoesNotExist()
    }

    // 6 — email section is hidden for Google auth users
    @Test
    fun sendCodeButton_doesNotExist_forGoogleAuthUser() {
        setContent(authProvider = AuthProvider.GOOGLE)

        composeTestRule
            .onNodeWithTag("sendCodeButton")
            .assertDoesNotExist()
    }

    // — helpers —

    private fun setContent(
        state: ProfileContract.State = ProfileContract.State(),
        authProvider: AuthProvider = AuthProvider.LOCAL,
        postIntent: (ProfileContract.Intent) -> Unit = {}
    ) {
        composeTestRule.setContent {
            CompositionLocalProvider(
                LocalAccountInfo provides AccountInfo(
                    token = "",
                    role = AuthenticationRole.CUSTOMER,
                    authProvider = authProvider
                )
            ) {
                ProfileContent(state = state, postIntent = postIntent)
            }
        }
    }
}
