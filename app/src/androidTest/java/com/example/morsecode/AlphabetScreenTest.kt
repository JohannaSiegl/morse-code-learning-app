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
import com.example.morsecode.componentView.AlphabetScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith



@RunWith(AndroidJUnit4::class)
class AlphabetScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun alphabetScreen_showsLettersList() {
        composeTestRule.setContent {
            AlphabetScreen(navController = rememberNavController())
        }

        composeTestRule.onNodeWithText("A").assertExists()
        composeTestRule.onNodeWithText(".-").assertExists()
    }

    @Test
    fun alphabetScreen_clickLetter_navigatesToLetterScreen() {
        val navController = TestNavHostController(ApplicationProvider.getApplicationContext())
        composeTestRule.setContent {
            navController.navigatorProvider.addNavigator(ComposeNavigator())
            AlphabetScreen(navController)
        }

        // Tippe z.B. auf den Buchstaben A
        composeTestRule.onNodeWithText("A").performClick()

        assert(navController.currentBackStackEntry?.destination?.route?.contains("letter/A") == true)
    }

}
