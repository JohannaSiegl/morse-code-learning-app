package com.example.morsecode.componentView

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.morsecode.ui.theme.MorsecodeTheme

val CardColor = Color(0xFF585858)

@Composable
fun HomeScreen(navController: NavHostController) {
    LazyColumn(
        contentPadding = PaddingValues(top = 0.dp, bottom = 24.dp, start = 32.dp, end = 32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp) // Spacer zwischen Cards
    ) {
        item {
            Title0Pad("Master the Code – One Letter at a Time")

            Spacer(modifier = Modifier.padding(16.dp))

            ModuleCard(
                title = "Single-element letters",
                levels = listOf("Level 1: E, T"),
                startLevel = 1,
                navController = navController
            )

            Spacer(modifier = Modifier.padding(16.dp))

            ModuleCard(
                title = "Two-element letters",
                levels = listOf("Level 2: I, A, N, M"),
                startLevel = 2,
                navController = navController
            )

            Spacer(modifier = Modifier.padding(16.dp))

            ModuleCard(
                title = "Three-element symbol letters",
                levels = listOf(
                    "Level 3: S, U, R, W",
                    "Level 4: D, K, G, O"
                ),
                startLevel = 3,
                navController = navController
            )

            Spacer(modifier = Modifier.padding(16.dp))

            ModuleCard(
                title = "Four-element letters",
                levels = listOf(
                    "Level 5: H, V, F",
                    "Level 6: L, P, J",
                    "Level 7: B, X, C",
                    "Level 8: Y, Z, Q"
                ),
                startLevel = 5,
                navController = navController
            )

            Spacer(modifier = Modifier.padding(16.dp))

            ModuleCard(
                title = "Review all letters",
                levels = listOf("Level 9: All letters"),
                startLevel = 9,
                navController = navController
            )

            Spacer(modifier = Modifier.padding(16.dp))

            ModuleCard(
                title = "Decode the Digits",
                levels = listOf(
                    "Level 10: 1–5",
                    "Level 11: 6–9, 0",
                    "Level 12: All numbers"
                ),
                startLevel = 10,
                navController = navController
            )

            Spacer(modifier = Modifier.padding(16.dp))

            ModuleCard(
                title = "Word Practice",
                levels = listOf(
                    "Level 13: 3-letter words",
                    "Level 14: 4-letter words",
                    "Level 15: 5-letter words",
                    "Level 16: 6-letter words",
                    "Level 17: 7-letter words",
                    "Level 18: 8-letter words",
                    "Level 19: 9-letter words",
                    "Level 20: 10-letter words"
                ),
                startLevel = 13,
                navController = navController
            )
        }
    }
}

@Composable
fun ModuleCard(
    title: String,
    levels: List<String>,
    startLevel: Int,
    navController: NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp))
            .background(CardColor, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        levels.forEachIndexed { index, levelLabel ->
            val levelNumber = startLevel + index
            LevelBadge(levelNumber, levelLabel) {
                // navController.navigate("level/$levelNumber")
                val learningLetters = levelMap[levelNumber]
                if (learningLetters != null && learningLetters.isNotEmpty()) {
                    navController.navigate("learn/$levelNumber/${learningLetters.first()}")
                } else {
                    navController.navigate("level/$levelNumber")
                }
            }
        }
    }
}

@Composable
fun LevelBadge(levelNumber: Int, label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}

val levelMap = mapOf(
    1 to listOf('E', 'T'),
    2 to listOf('I', 'A', 'N', 'M'),
    3 to listOf('S', 'U', 'R', 'W'),
    4 to listOf('D', 'K', 'G', 'O'),
    5 to listOf('H', 'V', 'F'),
    6 to listOf('L', 'P', 'J'),
    7 to listOf('B', 'X', 'C'),
    8 to listOf('Y', 'Z', 'Q'),
    10 to listOf('1', '2', '3', '4', '5'),
    11 to listOf('6', '7', '8', '9', '0'),
)

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    MorsecodeTheme {
        HomeScreen(navController = rememberNavController())
    }
}
