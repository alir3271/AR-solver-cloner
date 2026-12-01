package com.arsolver.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DashboardNavigationTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun dashboardOpensInstancesPlaceholder() {
        composeRule.onNodeWithText("AR Solver").assertIsDisplayed()
        composeRule.onNodeWithText("View instances").performClick()
        composeRule.onNodeWithText("Instance lifecycle and managed-profile support are planned for a later phase.").assertIsDisplayed()
    }
}
