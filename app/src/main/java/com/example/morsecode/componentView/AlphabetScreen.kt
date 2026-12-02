package com.example.morsecode.componentView

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.morsecode.R
import com.example.morsecode.componentModel.morseCodeList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphabetScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            Title32Pad(stringResource(R.string.alphabet_and_numbers))
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            LazyColumn {
                items(morseCodeList.dropLast(1)) { item ->
                    val (letter, morse) = item
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                // Row is clickable like a button
                                .clickable { navController.navigate("letter/${letter}") }
                                .padding(start = 32.dp, end = 32.dp, top = 24.dp, bottom = 24.dp)
                        ) {
                            Text(
                                text = letter.toString(),
                                modifier = Modifier.weight(1f),
                                fontSize = 20.sp,
                            )
                            Text(
                                text = morse,
                                modifier = Modifier
                                    .weight(2f)
                                    .padding(start = 48.dp),
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                            )
                            Text(
                                text = ">",
                                modifier = Modifier.weight(1f),
                                textAlign = TextAlign.End,
                                fontSize = 20.sp,
                            )
                        }
                        MyDivider()
                    }
                }
            }
        }
    }
}
