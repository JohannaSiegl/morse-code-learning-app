package com.example.morsecode.componentView

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.morsecode.R
import com.example.morsecode.componentModel.getFromSharedPreferences
import com.example.morsecode.componentModel.saveToSharedPreferences

@Composable
fun SettingsScreen(
    navController: NavHostController,
    levelCount: MutableState<Int>,
    starCount: MutableState<Int>
) {
    val context = LocalContext.current

    // Load stored values
    val savedUsername = remember { getFromSharedPreferences(context, "username") ?: "" }
    val savedWpm = remember { (getFromSharedPreferences(context, "wpm")?.toFloatOrNull() ?: 20f) }
    val savedFreq = remember { (getFromSharedPreferences(context, "frequency")?.toFloatOrNull() ?: 800f) }

    // Mutable states
    val savedUsernameState = remember { mutableStateOf(savedUsername)}
    val inputUsername = remember { mutableStateOf("") }
    var wpm by remember { mutableStateOf(savedWpm) }
    var frequency by remember { mutableStateOf(savedFreq) }

    Title32Pad(stringResource(R.string.settings))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 24.dp)
            .padding(top = 12.dp)
    ) {
        MyDivider(modifier = Modifier.padding(vertical = 12.dp))

        // Username
        SettingsRow(label = stringResource(R.string.username), value = savedUsernameState.value)

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputUsername.value,
                onValueChange = { inputUsername.value = it },
                label = { Text(stringResource(R.string.text_field_placeholder_change_username)) },
                modifier = Modifier
                    .weight(1f)
                    //.height(52.dp)  // same height as Button
                    .defaultMinSize(minHeight = 52.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    saveToSharedPreferences(context, "username", inputUsername.value)
                    savedUsernameState.value = inputUsername.value
                    inputUsername.value = ""
                },
                modifier = Modifier.height(52.dp)  // same height as TextField
            ) {
                Text(stringResource(R.string.save))
            }
        }

        MyDivider(modifier = Modifier.padding(vertical = 12.dp))

        // Language (hardcoded here)
        SettingsRow(label = stringResource(R.string.language), value = "English")

        MyDivider(modifier = Modifier.padding(vertical = 12.dp))

        // WPM
        SettingsRow(label = stringResource(R.string.wpm), value = "${wpm.toInt()}")
        Slider(
            value = wpm,
            onValueChange = {
                wpm = it
                saveToSharedPreferences(context, "wpm", it.toInt().toString())
            },
            valueRange = 1f..60f,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 12.dp)
        )

        MyDivider(modifier = Modifier.padding(vertical = 12.dp))

        // Frequency
        SettingsRow(label = stringResource(R.string.frequency), value = "${frequency.toInt()} Hz")
        Slider(
            value = frequency,
            onValueChange = {
                frequency = it
                saveToSharedPreferences(context, "frequency", it.toInt().toString())
            },
            valueRange = 600f..800f,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 12.dp)
        )

        MyDivider(modifier = Modifier.padding(vertical = 12.dp))

        // Reset all data
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Delete all data")

            Button(onClick = {
                // Set standard values
                saveToSharedPreferences(context, "username", "")
                saveToSharedPreferences(context, "starCount", "0")
                saveToSharedPreferences(context, "levelCount", "0")
                saveToSharedPreferences(context, "wpm", "20")
                saveToSharedPreferences(context, "frequency", "800")

                // Set local states
                savedUsernameState.value = ""
                inputUsername.value = ""
                wpm = 20f
                frequency = 800f

                // Update top bar
                levelCount.value = 0
                starCount.value = 0
            }) {
                Text("Reset all")
            }
        }

        MyDivider(modifier = Modifier.padding(vertical = 12.dp))
    }
}

@Composable
fun SettingsRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, modifier = Modifier.weight(1f), textAlign = TextAlign.Start)
        Text(text = value, modifier = Modifier.weight(1f), textAlign = TextAlign.End)
    }
}



