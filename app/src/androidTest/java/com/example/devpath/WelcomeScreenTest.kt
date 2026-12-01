package com.example.devpath

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * A Compose UI test: it launches the real app on a device or emulator,
 * finds things on screen by their text, and taps them like a user would.
 */
@RunWith(AndroidJUnit4::class)
class WelcomeScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun welcomeScreen_getStarted_opensDashboard() {
        // 1. The welcome screen is showing.
        composeRule.onNodeWithText("DevPath").assertIsDisplayed()
        composeRule.onNodeWithText("Your path into mobile dev").assertIsDisplayed()

        // 2. Tap "Get started".
        composeRule.onNodeWithText("Get started").performClick()

        // 3. The dashboard is showing.
        composeRule.onNodeWithText("Your progress").assertIsDisplayed()
    }
}
