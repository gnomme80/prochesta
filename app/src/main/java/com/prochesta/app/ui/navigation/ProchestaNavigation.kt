package com.prochesta.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.prochesta.app.ui.screens.HomeScreen
import com.prochesta.app.ui.screens.SettingsScreen
import com.prochesta.app.ui.screens.StreamSetupScreen

/**
 * Navigation destinations for Prochesta app
 */
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object StreamSetup : Screen("stream_setup")
    object Settings : Screen("settings")
}

/**
 * Main navigation composable for Prochesta
 */
@Composable
fun ProchestaNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onStartStream = { navController.navigate(Screen.StreamSetup.route) },
                onSettings = { navController.navigate(Screen.Settings.route) }
            )
        }

        composable(Screen.StreamSetup.route) {
            StreamSetupScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
