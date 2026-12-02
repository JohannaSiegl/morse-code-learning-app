package com.example.morsecode.componentView

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.morsecode.R
import com.example.morsecode.componentModel.*
import com.example.morsecode.ui.theme.ButtonTextColor
import com.example.morsecode.ui.theme.MorsecodeTheme
import com.example.morsecode.ui.theme.SpeechBubbleColor
import kotlinx.coroutines.delay

@Composable
fun LevelScreen(navController: NavController, level: Int) {
    val context = LocalContext.current
    val allLetters = morseCodeMap.keys.filter { it.isLetter() }
    val allDigits = morseCodeMap.keys.filter { it.isDigit() }

    val levelItems = remember(level) {
        val baseItems = when (level) {
            1 -> listOf('E', 'T')
            2 -> listOf('I', 'A', 'N', 'M')
            3 -> listOf('S', 'U', 'R', 'W')
            4 -> listOf('D', 'K', 'G', 'O')
            5 -> listOf('H', 'V', 'F')
            6 -> listOf('L', 'P', 'J')
            7 -> listOf('B', 'X', 'C')
            8 -> listOf('Y', 'Z', 'Q')
            9 -> allLetters
            10 -> listOf('1', '2', '3', '4', '5')
            11 -> listOf('6', '7', '8', '9', '0')
            12 -> allDigits
            in 13..20 -> {
                val wordLength = level - 10
                commonWordsByLength[wordLength]?.shuffled()?.take(6) ?: listOf()
            }
            else -> listOf()
        }

        // Funktion zum Erstellen einer Liste mit exakt 6 Items,
        // ggf. mit Wiederholungen, danach mischen:
        fun <T> generateSixItemsWithMinimumOneOfEach(items: List<T>): List<T> {
            if (items.isEmpty()) return emptyList()
            val result = mutableListOf<T>()

            // Zuerst: alle vorhandenen Items einmal aufnehmen
            result.addAll(items)

            // Dann: auffüllen bis 6, mit zufälligen Elementen aus items
            while (result.size < 6) {
                result.add(items.random())
            }

            return result.shuffled()
        }

        generateSixItemsWithMinimumOneOfEach(baseItems)
    }


    var currentIndex by remember { mutableStateOf(0) }
    var userInput by remember { mutableStateOf("") }
    val correctAnswers = remember { mutableStateListOf<Boolean>() }
    val currentItem = levelItems.getOrNull(currentIndex)

    var showDialog by remember { mutableStateOf(false) }
    var dialogMessage by remember { mutableStateOf("") }

    fun checkAnswer(input: String, correct: String) {
        val cleanInput = input.trim().uppercase()
        val isCorrect = cleanInput == correct.uppercase()
        correctAnswers.add(isCorrect)
        dialogMessage = if (isCorrect) "Correct!" else "False. Correct answer was $correct."
        showDialog = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Quit-Button
        if (currentIndex < levelItems.size) {
            // Zeige nur, solange noch Aufgaben offen sind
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

            SpeechBubbleAndBird("Let's see what you know  ")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (currentIndex < levelItems.size && currentItem != null) {
            Text("Item ${currentIndex + 1} of ${levelItems.size}")
            Spacer(modifier = Modifier.height(24.dp))

            // Play Button
            Button(onClick = {
                val wpm = getFromSharedPreferences(context, "wpm")?.toIntOrNull() ?: 20
                val freq = getFromSharedPreferences(context, "frequency")?.toIntOrNull() ?: 600
                playMorseCode(currentItem.toString(), wpm, freq)
            }) {
                Image(
                    painter = painterResource(id = R.drawable.volume_high),
                    contentDescription = "Play Morse"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Eingabe
            OutlinedTextField(
                value = userInput,
                onValueChange = { userInput = it },
                label = { Text("Your Answer") },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    checkAnswer(userInput, currentItem.toString())
                })
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Check Button
            Button(onClick = {
                checkAnswer(userInput, currentItem.toString())
            }) {
                Text("Check")
            }
        } else {
            // Ergebnisanzeige
            val totalCorrect = correctAnswers.count { it }
            val passed = totalCorrect >= 5
            val starsEarned = totalCorrect * 2

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Result for Level $level", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Correct answers: $totalCorrect / ${levelItems.size}")
                Text(if (passed) "Level passed!" else "Level failed.")
                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("+ $starsEarned ")
                    Image(
                        painter = painterResource(id = R.drawable.star),
                        contentDescription = "Star",
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        val oldLevel = getFromSharedPreferences(context, "levelCount")?.toIntOrNull() ?: 0
                        if (passed && level > oldLevel) {
                            saveToSharedPreferences(context, "levelCount", level.toString())
                        }
                        val oldStars = getFromSharedPreferences(context, "starCount")?.toIntOrNull() ?: 0
                        val newStars = oldStars + totalCorrect * 2
                        saveToSharedPreferences(context, "starCount", newStars.toString())

                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    }
                ) {
                    Text("Back to Home")
                }
            }
        }
    }

    if (showDialog) {
        showResultDialog(
            message = dialogMessage,
            onDismiss = {
                showDialog = false
                userInput = ""
                currentIndex++
            }
        )
    }
}

@Composable
fun showResultDialog(message: String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("OK") }
        },
        title = { Text(message) }
    )
}

@Preview(showBackground = true)
@Composable
fun LevelPreview() {
    MorsecodeTheme {
        LevelScreen(navController = rememberNavController(), 5)
    }
}