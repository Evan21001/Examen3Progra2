package com.virtualmovierental.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.virtualmovierental.app.ui.screens.*

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object MainMenu : Screen("main_menu")
    object UserProfile : Screen("user_profile")
    object MovieList : Screen("movie_list")
    object RentalReport : Screen("rental_report")
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.MainMenu.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.MainMenu.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.MainMenu.route) {
            MainMenuScreen(
                onNavigateToProfile = {
                    navController.navigate(Screen.UserProfile.route)
                },
                onNavigateToMovies = {
                    navController.navigate(Screen.MovieList.route)
                },
                onNavigateToRentalReport = {
                    navController.navigate(Screen.RentalReport.route)
                },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.UserProfile.route) {
            UserProfileScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.MovieList.route) {
            MovieListScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.RentalReport.route) {
            RentalReportScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

