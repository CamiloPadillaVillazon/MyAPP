package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.features.github.presentation.GithubScreen
import com.example.myapplication.features.login.presentation.LoginScreen
import com.example.myapplication.features.login.presentation.LoginViewModel
import com.example.myapplication.features.profile.presentation.ProfileScreen
import org.koin.androidx.compose.koinViewModel
import com.example.myapplication.features.movie.presentation.MovieScreen

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Profile.route
    ) {
        composable(Screen.Github.route) {
            GithubScreen(modifier = Modifier)
        }
        composable(Screen.Home.route) {

        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onGoToGithub = { navController.navigate(Screen.Github.route) },
                onGoToMovies = { navController.navigate(Screen.Movie.route) }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = koinViewModel<LoginViewModel>(),
                onForgotPassword = {
                    // navController.navigate(Screen.ForgotPassword.route)
                },
                onLoginSuccess = { navController.navigate(Screen.Profile.route) }
            )
        }
        composable(Screen.Movie.route) {
            MovieScreen()
//            val vm: com.example.myapplication.features.movie.presentation.MovieViewModel = koinViewModel()
//            com.example.myapplication.features.movie.presentation.MovieScreen(vm)



        }

    }
}