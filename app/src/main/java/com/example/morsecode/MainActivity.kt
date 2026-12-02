package com.example.morsecode

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.morsecode.componentView.AppNavigation
import com.example.morsecode.ui.theme.MorsecodeTheme
import com.example.morsecode.componentView.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MorsecodeTheme {
                val navController = rememberNavController()
                AppNavigation(navController)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MorsecodeTheme {
        // show app from home:
        //val navController = rememberNavController()
        //AppNavigation(navController)

        // show specific screen:
        LetterScreen(navController = rememberNavController(), 'B')
    }
}