package com.rangganf.islamicpresidents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rangganf.islamicpresidents.navigation.NavigationItem
import com.rangganf.islamicpresidents.navigation.Screen
import com.rangganf.islamicpresidents.ui.screen.AboutScreen
import com.rangganf.islamicpresidents.ui.screen.DetailScreen
import com.rangganf.islamicpresidents.ui.screen.FavoriteScreen
import com.rangganf.islamicpresidents.ui.screen.HomeScreen
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(navController: NavHostController) {
    // Menunggu selama beberapa detik sebelum berpindah ke layar utama
    LaunchedEffect(Unit) {
        delay(2000) // Menunggu selama 2 detik
        navController.navigate(Screen.Home.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
        }
    }

    // Tampilan Splash Screen
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        // Menampilkan logo atau teks lainnya di sini
        Text(
            text = "Islamic Presidents",
            fontSize = 24.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
// Fungsi utama yang menampilkan antarmuka pengguna aplikasi
@Composable
fun IslamicPresident(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Menentukan apakah BottomBar harus ditampilkan
    val shouldShowBottomBar = currentRoute != Screen.Splash.route && currentRoute != Screen.Detail.route

    // Membuat antarmuka pengguna utama menggunakan komponen Scaffold dan NavHost
    Scaffold(
        bottomBar = {
            // Menampilkan BottomBar kecuali jika rutenya adalah DetailScreen atau SplashScreen
            if (shouldShowBottomBar) {
                BottomBar(navController)
            }
        },
        modifier = modifier
    ) { innerPadding ->
        // Konfigurasi NavHost untuk menangani navigasi antar layar
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route, // Ganti start destination ke SplashScreen
            modifier = Modifier.padding(innerPadding)
        ) {
            // Konfigurasi navigasi ke layar SplashScreen
            composable(Screen.Splash.route) {
                SplashScreen(navController)
            }
            // Konfigurasi navigasi ke layar HomeScreen
            composable(Screen.Home.route) {
                HomeScreen(
                    navigateToDetail = { islamicPresidentId ->
                        navController.navigate(Screen.Detail.createRoute(islamicPresidentId))
                    }
                )
            }
            // Konfigurasi navigasi ke layar FavoriteScreen
            composable(Screen.Favorite.route) {
                FavoriteScreen(
                    navigateToDetail = { islamicPresidentId ->
                        navController.navigate(Screen.Detail.createRoute(islamicPresidentId))
                    }
                )
            }
            // Konfigurasi navigasi ke layar AboutScreen
            composable(Screen.Profile.route) {
                AboutScreen()
            }
            // Konfigurasi navigasi ke layar DetailScreen dengan argumen androVerId
            composable(
                route = Screen.Detail.route,
                arguments = listOf(
                    navArgument("androVerId") { type = NavType.IntType }
                )
            ) {
                val id = it.arguments?.getInt("androVerId") ?: -1
                DetailScreen(
                    presidentId = id,
                    navigateBack = {
                        navController.navigateUp()
                    }
                )
            }
        }
    }
}

// Komponen BottomBar yang menampilkan item navigasi dan ikon sesuai rute saat ini
@Composable
private fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    // Mendapatkan informasi rute saat ini dari back stack navigation
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Daftar item navigasi dengan ikon dan teks yang sesuai
    val navigationItems = listOf(
        NavigationItem(
            title = stringResource(R.string.menu_home),
            icon = Icons.Outlined.Home,
            iconSelected = Icons.Filled.Home,
            screen = Screen.Home
        ),
        NavigationItem(
            title = stringResource(R.string.menu_favorite),
            icon = Icons.Outlined.FavoriteBorder,
            iconSelected = Icons.Filled.Favorite,
            screen = Screen.Favorite
        ),
        NavigationItem(
            title = stringResource(R.string.menu_profile),
            icon = Icons.Outlined.AccountCircle,
            iconSelected = Icons.Filled.AccountCircle,
            screen = Screen.Profile
        ),
    )

    // Menampilkan NavigationBar dengan NavigationBarItem sesuai dengan rute saat ini
    NavigationBar(
        modifier = modifier
    ) {
        navigationItems.forEach { item ->
            NavigationBarItem(
                icon = {
                    // Menampilkan ikon yang sesuai dengan rute saat ini
                    Icon(
                        imageVector = if (currentRoute == item.screen.route) item.iconSelected else item.icon,
                        contentDescription = item.title
                    )
                },
                selected = currentRoute == item.screen.route,
                label = {
                    // Menampilkan teks item navigasi dengan tebal jika rute saat ini sesuai
                    Text(
                        item.title,
                        fontWeight = if (currentRoute == item.screen.route) FontWeight.Bold else FontWeight.Normal,
                    )
                },
                onClick = {
                    // Melakukan navigasi ke rute yang sesuai dengan item navigasi yang diklik
                    navController.navigate(item.screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        restoreState = true
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}