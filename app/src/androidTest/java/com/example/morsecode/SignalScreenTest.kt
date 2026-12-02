package com.example.morsecode

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.morsecode.componentView.SignalScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SignalScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun signalScreen_inputMessage_andStartSignalButton() {
        composeTestRule.setContent {
            SignalScreen(navController = rememberNavController())
        }

        composeTestRule.onNodeWithText("Enter your message").performTextInput("SOS")
        composeTestRule.onNodeWithText("Start Signal").performClick()
    }

    @Test
    fun signalScreen_inputPersistsAfterTyping() {
        composeTestRule.setContent {
            SignalScreen(navController = rememberNavController())
        }

        val testMessage = "HELLO"

        composeTestRule.onNode(hasSetTextAction()).performTextInput(testMessage)
        composeTestRule.onNodeWithText(testMessage).assertExists()
    }

}
