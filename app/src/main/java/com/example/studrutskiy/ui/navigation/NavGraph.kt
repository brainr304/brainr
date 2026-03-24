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
    object AvatarPickerLight : Screen("avatar_picker_light")
    object AvatarPickerDark : Screen("avatar_picker_dark")
    object CanteenLight : Screen("canteen_light")
    object CanteenDark : Screen("canteen_dark")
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
        composable(Screen.MainQRLight.route) {
            MainQRLight(
                onAvatarClick = { navController.navigate(Screen.AvatarPickerLight.route) },
                onThemeToggle = { navController.navigate(Screen.MainQRDark.route) },
                onCanteenClick = { navController.navigate(Screen.CanteenLight.route) },
                onLogoutClick = { 
                    navController.navigate(Screen.LoginLight.route) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.MainQRDark.route) {
            MainQRDark(
                onAvatarClick = { navController.navigate(Screen.AvatarPickerDark.route) },
                onThemeToggle = { navController.navigate(Screen.MainQRLight.route) },
                onCanteenClick = { navController.navigate(Screen.CanteenDark.route) },
                onLogoutClick = { 
                    navController.navigate(Screen.LoginDark.route) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.AvatarPickerLight.route) {
            AvatarPickerLight(
                onBack = { navController.popBackStack() },
                onThemeToggle = { navController.navigate(Screen.AvatarPickerDark.route) },
                onConfirm = { navController.navigate(Screen.MainQRLight.route) }
            )
        }
        composable(Screen.AvatarPickerDark.route) {
            AvatarPickerDark(
                onBack = { navController.popBackStack() },
                onThemeToggle = { navController.navigate(Screen.AvatarPickerLight.route) },
                onConfirm = { navController.navigate(Screen.MainQRDark.route) }
            )
        }
        composable(Screen.CanteenLight.route) {
            CanteenLight(
                onBack = { navController.popBackStack() },
                onThemeToggle = { navController.navigate(Screen.CanteenDark.route) }
            )
        }
        composable(Screen.CanteenDark.route) {
            CanteenDark(
                onBack = { navController.popBackStack() },
                onThemeToggle = { navController.navigate(Screen.CanteenLight.route) }
            )
        }


    }
}
