package com.example.counter

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class CounterScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun counter_incrementsAndDecrements() {
        composeTestRule.setContent {
            CounterScreen()
        }

        // Check initial state
        composeTestRule.onNodeWithText("0").assertExists()

        // Increment
        composeTestRule.onNodeWithText("+1").performClick()
        composeTestRule.onNodeWithText("1").assertExists()

        // Decrement
        composeTestRule.onNodeWithText("-1").performClick()
        composeTestRule.onNodeWithText("0").assertExists()
    }
}
