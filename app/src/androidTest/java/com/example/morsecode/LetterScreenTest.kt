package com.example.morsecode

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.morsecode.componentView.LetterScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LetterScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun letterScreen_displaysLetterAndMorse_andPlayButton() {
        composeTestRule.setContent {
            LetterScreen(navController = rememberNavController(), letter = 'A')
        }

        composeTestRule.onNodeWithText("A").assertExists()
        composeTestRule.onNodeWithText(".-").assertExists()
        composeTestRule.onNode(hasClickAction() and hasAnyAncestor(hasText(".-"))).assertExists()
    }

    @Test
    fun letterScreen_playButton_isClickable() {
        composeTestRule.setContent {
            LetterScreen(navController = rememberNavController(), letter = 'S')
        }

        // Klick auf Play-Button (Icon ohne Text – daher mit ContentDescription)
        composeTestRule.onNodeWithContentDescription("Play Audio").assertIsDisplayed().performClick()
    }

}
