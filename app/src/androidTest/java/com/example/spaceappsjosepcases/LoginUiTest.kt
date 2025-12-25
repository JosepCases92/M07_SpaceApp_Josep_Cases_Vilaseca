package com.example.spaceappsjosepcases

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.spaceappsjosepcases.navigation.AppNavGraph
import com.example.spaceappsjosepcases.navigation.Routes
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.activity.compose.setContent


@RunWith(AndroidJUnit4::class)
class LoginUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun loginWithValidCredentials_navigatesToRocketList() {

        composeTestRule.activity.setContent {
            AppNavGraph(startDestination = Routes.LOGIN)
        }

        composeTestRule
            .onNodeWithTag("emailField")
            .assertIsDisplayed()
            .performTextInput("admin@lasalle.es")

        composeTestRule
            .onNodeWithTag("passwordField")
            .assertIsDisplayed()
            .performTextInput("admin1234")

        composeTestRule
            .onNodeWithTag("loginButton")
            .performClick()

        composeTestRule
            .onNodeWithText("SpaceApps")
            .assertIsDisplayed()
    }
}

