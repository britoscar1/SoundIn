package com.example.soundin.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.serialization.RouteEncoder
import com.example.soundin.ui.screens.LoginScreen
import com.example.soundin.ui.screens.MainScreen
import com.example.soundin.ui.screens.PlaylistDetailScreen
import com.example.soundin.ui.screens.RegisterScreen
import com.example.soundin.viewModel.UserSessionViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    sessionViewModel: UserSessionViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(Routes.REGISTER)
                },
                sessionViewModel = sessionViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.MAIN)
                },

            )
        }
        composable(Routes.REGISTER) {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.LOGIN) {inclusive = true}
                    }
                })
        }
        composable(Routes.MAIN) {
            MainScreen(
                sessionViewModel = sessionViewModel,
                onLogout = {
                    sessionViewModel.logout()
                    navController.navigate(Routes.LOGIN){
                        popUpTo(Routes.MAIN) { inclusive = true}
                    }
                },
                onNavigateToPlaylistDetail = { playlist ->
                    navController.navigate("playlistDetail/{playlistId")
                }
            )
        }
        composable(Routes.PLAYLIST_DETAIL,
            arguments = listOf(navArgument("playlistId"){ NavType.IntType})
            )
        { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getInt("playlistId") ?: 0
            PlaylistDetailScreen ( onNavigateBack = {navController.popBackStack()})
        }

    }
}
