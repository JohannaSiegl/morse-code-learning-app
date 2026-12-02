package com.example.morsecode.componentView

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.morsecode.R
import com.example.morsecode.componentModel.getFromSharedPreferences
import com.example.morsecode.componentModel.playMorseCode
import com.example.morsecode.componentModel.toMorse
import com.example.morsecode.ui.theme.ButtonTextColor
import com.example.morsecode.ui.theme.SpeechBubbleColor

@Composable
fun LearningScreen(
    navController: NavHostController,
    letter: Char,
    nextRoute: String? // entweder nächste Buchstabe oder "level/X"
) {
    val context = LocalContext.current
    val wpm = getFromSharedPreferences(context, "wpm")?.toIntOrNull() ?: 20
    val frequency = getFromSharedPreferences(context, "frequency")?.toIntOrNull() ?: 800
    val letterStr = letter.toString()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Quit-Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            TextButton(onClick = {
                navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                }
            }) {
                Text("Quit")
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        SpeechBubbleAndBird("Let's learn together  ")

        Spacer(modifier = Modifier.height(28.dp))

        // Buchstabe und Morsecode
        Text(
            text = letterStr,
            fontSize = 76.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = toMorse(letterStr),
            fontSize = 56.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(28.dp))

        Button(onClick = { playMorseCode(letterStr, wpm, frequency) }) {
            Image(
                painter = painterResource(id = R.drawable.volume_high),
                contentDescription = "Play Morse"
            )
        }

        Spacer(modifier = Modifier.height(64.dp))

        // Weiter-Button
        if (nextRoute != null) {
            Button(onClick = { navController.navigate(nextRoute) }) {
                Text("Next")
            }
        }
    }
}
