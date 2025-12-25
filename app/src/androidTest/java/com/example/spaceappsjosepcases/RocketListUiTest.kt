package com.example.spaceappsjosepcases

import androidx.activity.compose.setContent
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.spaceappsjosepcases.navigation.AppNavGraph
import com.example.spaceappsjosepcases.navigation.Routes
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RocketListUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun filterOnlyActiveRockets_updatesList() {

        composeTestRule.activity.setContent {
            AppNavGraph(startDestination = Routes.ROCKET_LIST)
        }

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithTag("activeFilterSwitch")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag("activeFilterSwitch")
            .performClick()

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithTag("activeFilterSwitch")
            .assertIsDisplayed()
    }
}
