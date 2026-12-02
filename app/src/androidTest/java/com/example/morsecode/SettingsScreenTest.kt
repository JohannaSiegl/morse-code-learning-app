package com.example.morsecode

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule

import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
//import androidx.compose.ui.test.isSlider
import androidx.compose.ui.test.swipeRight

import androidx.navigation.compose.rememberNavController

import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

import androidx.test.ext.junit.runners.AndroidJUnit4

import com.example.morsecode.componentView.SettingsScreen


@RunWith(AndroidJUnit4::class)
class SettingsScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun settingsScreen_usernameChangeAndSliderTest() {
        composeTestRule.setContent {
            SettingsScreen(navController = rememberNavController())
        }

        composeTestRule.onNodeWithText("Change username").performTextInput("TestUser")
        composeTestRule.onNodeWithText("Save").performClick()

        composeTestRule.onNodeWithText("TestUser").assertExists()
    }

/*    @Test
    fun settingsScreen_wpmSliderChangesValue() {
        composeTestRule.setContent {
            SettingsScreen(navController = rememberNavController())
        }

        // Finde den Slider über den Text daneben
        val newWpm = 40f
        composeTestRule.onNode(hasText("WPM")).assertExists()

        // Wir können den Slider nur indirekt testen, z.B. über den erwarteten Text nach Änderung
        composeTestRule.onAllNodes(isSlider())[0].performTouchInput {
            swipeRight()  // verändert WPM
        }

        // Annahme: Der Text "40" erscheint danach im UI (je nach Implementierung kann das variieren)
        composeTestRule.waitUntil(timeoutMillis = 2000) {
            composeTestRule.onAllNodesWithText("40").fetchSemanticsNodes().isNotEmpty()
        }
    }*/

}

