package com.example.myapplication.navigation

sealed class Screen(val route: String) {
    object Home: Screen("home")
    object Github: Screen("github")
    object Profile: Screen("profile")
    object Login: Screen("login")
    object Movie : Screen("movie")
}