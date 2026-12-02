package com.example.morsecode.componentView

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.morsecode.*
import com.example.morsecode.componentModel.getFromSharedPreferences
import com.example.morsecode.componentView.LevelScreen


@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    val context = LocalContext.current
    val levelCount = remember { mutableStateOf(0) }
    val starCount = remember { mutableStateOf(0) }

    LaunchedEffect(navController.currentBackStackEntryAsState().value?.destination?.route) {
        levelCount.value = getFromSharedPreferences(context, "levelCount")?.toIntOrNull() ?: 0
        starCount.value = getFromSharedPreferences(context, "starCount")?.toIntOrNull() ?: 0
    }


    val navItems = listOf(
        BottomNavItem("home", R.drawable.home, stringResource(R.string.home)),
        BottomNavItem("alphabet", R.drawable.alphabetical_variant, stringResource(R.string.alphabet)),
        //BottomNavItem("multiplayer", R.drawable.podium, stringResource(R.string.multiplayer)),
        BottomNavItem("signal", R.drawable.alarm_light, stringResource(R.string.signal)),
        BottomNavItem("settings", R.drawable.cog, stringResource(R.string.settings))
    )

    Scaffold(
        topBar = {
            AppTopBar(level = levelCount.value, star = starCount.value)
        },
        bottomBar = {
            BottomNavBar(navController = navController, items = navItems)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") { HomeScreen(navController) }
            composable("alphabet") { AlphabetScreen(navController) }
            composable(
                route = "letter/{letter}",
                arguments = listOf(navArgument("letter") { type = NavType.StringType })
            ) { backStackEntry ->
                val letterArg = backStackEntry.arguments?.getString("letter")?.firstOrNull() ?: ' '
                LetterScreen(navController, letterArg)
            }
            //composable("multiplayer") { MultiplayerScreen(navController) }
            composable("signal") { SignalScreen(navController) }
            composable("settings") {
                SettingsScreen(navController, levelCount, starCount) }
            composable(
                route = "level/{levelNumber}",
                arguments = listOf(navArgument("levelNumber") { type = NavType.IntType })
            ) { backStackEntry ->
                val level = backStackEntry.arguments?.getInt("levelNumber") ?: 1
                LevelScreen(navController, level)
            }
            composable("learn/{level}/{letter}") { backStackEntry ->
                val level = backStackEntry.arguments?.getString("level")?.toIntOrNull() ?: 1
                val letter = backStackEntry.arguments?.getString("letter")?.firstOrNull() ?: 'A'
                val next = getNextLearningRoute(level, letter)
                LearningScreen(navController, letter, next)
            }

        }
    }
}

fun getNextLearningRoute(level: Int, currentLetter: Char): String? {
    val letters = levelMap[level] ?: return "level/$level"
    val currentIndex = letters.indexOf(currentLetter)
    return if (currentIndex in letters.indices && currentIndex < letters.size - 1) {
        "learn/$level/${letters[currentIndex + 1]}"
    } else {
        "level/$level"
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(level: Int, star: Int) {
    TopAppBar(
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text(
                    text = "Level $level",
                    fontSize = 16.sp
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.star),
                        contentDescription = "Star",
                        modifier = Modifier
                            .size(28.dp)
                            .padding(end = 4.dp)
                    )
                    Text(
                        text = "$star",
                        fontSize = 16.sp
                    )
                }
            }
        }
    )
}

@Composable
fun BottomNavBar(navController: NavHostController, items: List<BottomNavItem>) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
    ) {
        val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

        items.forEach { item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(id = item.iconResId),
                        contentDescription = item.label
                    )
                },
                label = { Text(item.label) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}

data class BottomNavItem(
    val route: String,
    val iconResId: Int,
    val label: String
)
