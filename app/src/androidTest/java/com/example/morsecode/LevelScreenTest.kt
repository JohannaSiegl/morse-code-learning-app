package com.example.morsecode

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.waitUntilDoesNotExist

import androidx.navigation.compose.rememberNavController

import androidx.test.ext.junit.runners.AndroidJUnit4

import com.example.morsecode.componentView.LevelScreen

import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class LevelScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun levelScreen_userInputAndCheckButton_works() {
        composeTestRule.setContent {
            LevelScreen(navController = rememberNavController(), level = 1)
        }

        composeTestRule.onNodeWithText("Your Answer").performTextInput("E")
        composeTestRule.onNodeWithText("Check").performClick()
        composeTestRule.onNodeWithText("Correct!").assertExists()
    }

/*    @Test
    fun levelScreen_failsLevel_withWrongAnswers() {
        composeTestRule.setContent {
            LevelScreen(navController = rememberNavController(), level = 1)
        }

        repeat(6) {
            composeTestRule.onNodeWithText("Your Answer").performTextInput("Z")
            composeTestRule.onNodeWithText("Check").performClick()
            composeTestRule.waitUntilDoesNotExist(hasText("Correct!"), timeoutMillis = 2000)
        }

        composeTestRule.onNodeWithText("Level failed.").assertExists()
    }*/

}
