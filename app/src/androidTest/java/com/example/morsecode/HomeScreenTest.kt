package com.example.morsecode

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick

import androidx.navigation.compose.rememberNavController
import androidx.navigation.testing.TestNavHostController
import androidx.navigation.compose.ComposeNavigator

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.core.app.ApplicationProvider

import com.example.morsecode.componentView.HomeScreen

import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun checkHomeScreenDisplaysLevelButtons() {
        composeTestRule.setContent {
            HomeScreen(navController = rememberNavController())
        }

        composeTestRule.onNodeWithText("Level 1: E, T").assertExists()
        composeTestRule.onNodeWithText("Level 10: 1-5").assertExists()
    }

    @Test
    fun homeScreen_clickLevelNavigatesToLevelScreen() {
        val navController = TestNavHostController(ApplicationProvider.getApplicationContext())
        composeTestRule.setContent {
            navController.navigatorProvider.addNavigator(ComposeNavigator())
            HomeScreen(navController)
        }

        composeTestRule.onNodeWithText("Level 1: E, T").performClick()

        // Prüfe, ob der navController zur richtigen Route navigiert
        assert(navController.currentBackStackEntry?.destination?.route?.contains("level/1") == true)
    }

}
