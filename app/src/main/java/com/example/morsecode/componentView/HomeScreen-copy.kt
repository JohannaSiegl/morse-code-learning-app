/*
package com.example.morsecode.componentView

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.morsecode.ui.theme.MorsecodeTheme

@Composable
fun HomeScreen(navController: NavHostController) {
    val context = LocalContext.current

    LazyColumn(modifier = Modifier.padding(horizontal = 32.dp)) {
        item {
            Title0Pad("Master the Code – ")
            Title0Pad("One Letter at a Time")
            //Title0Pad("Letters")
            LetterSection("Single-element letters", listOf("Level 1:\nE, T"), navController, 1)
            LetterSection("Two-element letters", listOf("Level 2:\nI, A, N, M"), navController, 2)
            LetterSection("Three-element symbol letters", listOf(
                "Level 3:\nS, U, R, W",
                "Level 4:\nD, K, G, O"
            ), navController, 3)
            LetterSection("Four-element letters", listOf(
                "Level 5:\nH, V, F",
                "Level 6:\nL, P, J",
                "Level 7:\nB, X, C",
                "Level 8:\nY, Z, Q"
            ), navController, 5)
            LetterSection("Review all letters", listOf("Level 9:\nAll letters"), navController, 9)
            Spacer(modifier = Modifier.padding(16.dp))
            MyDivider(modifier = Modifier.padding(vertical = 12.dp))
            Title0Pad("Decode the Digits")
            CenteredButton("Level 10:\n1-5") { navController.navigate("level/10") }
            CenteredButton("Level 11:\n6-9, 0") { navController.navigate("level/11") }
            CenteredButton("Level 12:\nAll numbers") { navController.navigate("level/12") }
            Spacer(modifier = Modifier.padding(16.dp))
            Title0Pad("Word Practice")
            for (i in 3..10) {
                val level = i + 10
                CenteredButton("Level $level:\n$i letter words") {
                    navController.navigate("level/$level")
                }
            }
        }
    }
}

@Composable
fun LetterSection(title: String, levels: List<String>, navController: NavHostController, startLevel: Int) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {
        Text(
            text = title,
            fontSize = 16.sp,
            modifier = Modifier.fillMaxWidth()
        )
        levels.forEachIndexed { index, levelLabel ->
            val levelNumber = startLevel + index
            CenteredButton(levelLabel) {
                navController.navigate("level/$levelNumber")
            }
        }
    }
}

@Composable
fun CenteredButton(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .padding(vertical = 4.dp)
                .fillMaxWidth(0.6f),
                */
/*.shadow(
                    elevation = 8.dp, // Höhe des Schattens
                    shape = RoundedCornerShape(12.dp), // sollte zum Button-Shape passen
                    ambientColor = Color.Black, // optional
                    spotColor = Color.Black)     // optional*//*

                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
        ) {
            Text(
                text = text,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    MorsecodeTheme {
        // show app from home:
        //val navController = rememberNavController()
        //AppNavigation(navController)

        // show specific screen:
        HomeScreen(navController = rememberNavController())
    }
}*/
