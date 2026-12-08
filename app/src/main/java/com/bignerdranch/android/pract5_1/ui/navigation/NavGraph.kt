package com.bignerdranch.android.pract5_1.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.bignerdranch.android.pract5_1.ui.screens.DetailScreen
import com.bignerdranch.android.pract5_1.ui.screens.ListScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ListScreen(
                navController = navController,
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange
            )
        }
        composable("detail/{specialtyId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("specialtyId")?.toInt() ?: 0
            DetailScreen(navController = navController, specialtyId = id)
        }
    }
}