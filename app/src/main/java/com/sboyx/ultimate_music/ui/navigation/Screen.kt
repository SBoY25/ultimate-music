package com.sboyx.ultimate_music.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Splash : Screen("splash", "Splash", Icons.Default.Home)
    object Login : Screen("login", "Login", Icons.Default.Home)
    object Register : Screen("register", "Register", Icons.Default.Home)
    object Main : Screen("main", "Main", Icons.Default.Home)
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Recent : Screen("recent", "Recent", Icons.Default.Refresh)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}
