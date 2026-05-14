package com.rangganf.islamicpresidents.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Profile : Screen("profile")
    object Favorite : Screen("favorite")
    object Splash : Screen("splash")
    object Detail : Screen("home/{androVerId}") {
        fun createRoute(androVerId: Int) = "home/$androVerId"
    }
}
