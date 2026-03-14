package com.example.studrutskiy.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.studrutskiy.ui.screens.*

sealed class Screen(val route: String) {
    object LoginLight : Screen("login_light")
    object LoginDark : Screen("login_dark")
    object MainQRLight : Screen("main_qr_light")
    object MainQRDark : Screen("main_qr_dark")
}


@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.LoginLight.route
    ) {
        composable(Screen.LoginLight.route) {
            LoginLight(
                onLoginClick = { navController.navigate(Screen.MainQRLight.route) },
                onThemeToggle = { navController.navigate(Screen.LoginDark.route) }
            )
        }
        composable(Screen.LoginDark.route) {
            LoginDark(
                onLoginClick = { navController.navigate(Screen.MainQRDark.route) },
                onThemeToggle = { navController.navigate(Screen.LoginLight.route) }
            )
        }
        composable(Screen.MainQRDark.route) {
            MainQRDark()
        }


        composable(Screen.MainQRLight.route) {
            MainQRLight()
        }
    }
}
