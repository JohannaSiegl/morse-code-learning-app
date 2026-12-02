package com.example.morsecode.componentView

import android.app.Activity
import android.os.Looper
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.morsecode.R
import com.example.morsecode.componentModel.*
import com.example.morsecode.ui.theme.MorsecodeTheme

@Composable
fun SignalScreen(navController: NavHostController) {
    val context = LocalContext.current
    val activity = context as Activity

    val wpmString = getFromSharedPreferences(context, "wpm")
    val wpm = wpmString?.toIntOrNull() ?: 20

    val frequencyString = getFromSharedPreferences(context, "frequency")
    val frequency = frequencyString?.toIntOrNull() ?: 800

    val inputMessage = remember { mutableStateOf("") }

    val backgroundColor = remember { mutableStateOf(Color(0xFF3B3D75)) }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor.value)
    ) {
        Title32Pad("Signal")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.signal_screen_description_text),
                modifier = Modifier.padding(vertical = 24.dp)
            )

            OutlinedTextField(
                value = inputMessage.value,
                onValueChange = { inputMessage.value = it },
                modifier = Modifier
                    .height(100.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    showMorseLight(
                        activity = activity,
                        text = inputMessage.value,
                        wpm = wpm,
                        flashBackground = { duration ->
                            backgroundColor.value = Color.White
                            android.os.Handler(Looper.getMainLooper()).postDelayed({
                                backgroundColor.value = Color(0xFF3B3D75) // meine Hintergrundfarbe
                            }, duration)
                        }
                    )
                }
            ) {
                Text(stringResource(R.string.start_signal_button))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MorsecodeTheme {
        SignalScreen(navController = rememberNavController())
    }
}