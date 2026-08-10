package com.example.greentasty.feature.dashboard.book_table.presentation.book_table

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.navigation.NavHostController
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.model.AccountInfo
import com.example.greentasty.core.common.model.AuthProvider
import com.example.greentasty.feature.dashboard.book_table.domain.model.LocationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TimeSlotModel
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.components.providers.NavigationProvider
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class BookTableContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // 1 — no date or time selected → Find Table button disabled
    @Test
    fun findTableButton_isDisabled_whenDateAndTimeAreEmpty() {
        setContent(state = BookTableContract.State())

        composeTestRule
            .onNodeWithTag("findTableButton")
            .assertIsNotEnabled()
    }

    // 2 — only date selected, no time → Find Table button still disabled
    @Test
    fun findTableButton_isDisabled_whenOnlyDateIsSelected() {
        setContent(state = BookTableContract.State(selectedDate = "Mar 14, 2028"))

        composeTestRule
            .onNodeWithTag("findTableButton")
            .assertIsNotEnabled()
    }

    // 3 — both date and time selected → Find Table button enabled
    @Test
    fun findTableButton_isEnabled_whenDateAndTimeAreSelected() {
        setContent(
            state = BookTableContract.State(
                selectedDate = "Mar 14, 2028",
                selectedTime = "12:00 p.m."
            )
        )

        composeTestRule
            .onNodeWithTag("findTableButton")
            .assertIsEnabled()
    }

    // 4 — time field is disabled when no date has been picked yet
    @Test
    fun timeField_isDisabled_whenDateIsNotSelected() {
        setContent(state = BookTableContract.State())

        composeTestRule
            .onNodeWithTag("timeField")
            .assertIsNotEnabled()
    }

    // 5 — time field becomes enabled once a date is selected
    @Test
    fun timeField_isEnabled_whenDateIsSelected() {
        setContent(state = BookTableContract.State(selectedDate = "Mar 14, 2028"))

        composeTestRule
            .onNodeWithTag("timeField")
            .assertIsEnabled()
    }

    // 6 — tables in state → results section is displayed
    @Test
    fun tableResults_areDisplayed_whenTablesAreNonEmpty() {
        setContent(state = BookTableContract.State(tables = sampleTables()))

        composeTestRule
            .onNodeWithTag("tableResults")
            .assertIsDisplayed()
    }

    // 7 — search performed but no tables found → "no tables" message shown
    @Test
    fun noTablesMessage_isDisplayed_whenSearchPerformedWithNoTables() {
        setContent(
            state = BookTableContract.State(
                isSearchPerformed = true,
                tables = emptyList()
            )
        )

        composeTestRule
            .onNodeWithTag("noTablesMessage")
            .assertIsDisplayed()
    }

    // 8 — search not yet performed → neither results nor no-tables message shown
    @Test
    fun tableResults_and_noMessage_notDisplayed_whenSearchNotPerformed() {
        setContent(state = BookTableContract.State())

        composeTestRule.onNodeWithTag("tableResults").assertDoesNotExist()
        composeTestRule.onNodeWithTag("noTablesMessage").assertDoesNotExist()
    }

    // 9 — clicking Find Table fires FindTable intent (authenticated user)
    @Test
    fun postIntent_findTable_isCalled_whenFindTableButtonClicked() {
        val captured = mutableListOf<BookTableContract.Intent>()

        setContent(
            state = BookTableContract.State(
                selectedDate = "Mar 14, 2028",
                selectedTime = "12:00 p.m."
            ),
            postIntent = { captured.add(it) }
        )

        composeTestRule
            .onNodeWithTag("findTableButton")
            .performClick()

        assertTrue(captured.any { it is BookTableContract.Intent.FindTable })
    }

    // — helpers —

    private fun setContent(
        state: BookTableContract.State,
        postIntent: (BookTableContract.Intent) -> Unit = {}
    ) {
        composeTestRule.setContent {
            val context = LocalContext.current
            val navController = remember { NavHostController(context) }
            CompositionLocalProvider(
                LocalNavigation provides NavigationProvider(navController),
                LocalAccountInfo provides AccountInfo(
                    token = "",
                    role = AuthenticationRole.CUSTOMER,
                    authProvider = AuthProvider.LOCAL
                )
            ) {
                BookTableContent(state = state, postIntent = postIntent)
            }
        }
    }

    private fun sampleTables() = listOf(
        TableModel(
            tableId = "1",
            tableNumber = 1,
            capacity = 4,
            locationAddress = "43 Rustaveli Avenue",
            imageUrl = "",
            date = "Mar 14, 2028",
            availableSlots = listOf(
                TimeSlotModel("s1", "10:30 a.m.", "12:00 p.m."),
                TimeSlotModel("s2", "12:15 p.m.", "1:45 p.m.")
            )
        )
    )
}
