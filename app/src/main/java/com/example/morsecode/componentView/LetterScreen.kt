package com.example.morsecode.componentView

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.morsecode.R
import com.example.morsecode.componentModel.getFromSharedPreferences
import com.example.morsecode.componentModel.playMorseCode
import com.example.morsecode.componentModel.toMorse

@Composable
fun LetterScreen(navController: NavHostController, letter: Char) {
    val context = LocalContext.current

    val wpmString = getFromSharedPreferences(context, "wpm")
    val wpm = wpmString?.toIntOrNull() ?: 20

    val frequencyString = getFromSharedPreferences(context, "frequency")
    val frequency = frequencyString?.toIntOrNull() ?: 800

    val letterStr = letter.toString()

    Box(
        modifier = Modifier.padding(horizontal = 32.dp, vertical = 12.dp)
    ) {
        Button(
            onClick = { navController.popBackStack() }  // back to previous screen
        ) {
            Text(text = "<")
        }
    }

    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {

        Text(
            text = letterStr,
            fontSize = 76.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = toMorse(letterStr),
            fontSize = 56.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 56.dp)
        )
        Button(
            onClick = { playMorseCode(letterStr, wpm, frequency) }
        ) {
            Image(
                painter = painterResource(R.drawable.volume_high),
                contentDescription = stringResource(R.string.play_audio)
            )
        }
    }
}