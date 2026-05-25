package com.example.proyecto3.navegation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.proyecto3.screens.*
import com.example.proyecto3.viewmodel.MangaViewModel

sealed class BottomBarScreen(val route: String, val title: String, val icon: ImageVector) {
    object Biblioteca : BottomBarScreen("biblioteca", "Inicio", Icons.Default.Home)
    object Historial : BottomBarScreen("historial", "Historial", Icons.AutoMirrored.Filled.List)
    object Perfil : BottomBarScreen("perfil", "Perfil", Icons.Default.Person)
}

@Composable
fun AppNavigation(viewModel: MangaViewModel) {
    val navController = rememberNavController()
    val screens = listOf(BottomBarScreen.Biblioteca, BottomBarScreen.Historial, BottomBarScreen.Perfil)

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            // Ocultar barra en pantallas de registro o detalle
            val showBottomBar = screens.any { it.route == currentDestination?.route }

            if (showBottomBar) {
                NavigationBar(containerColor = Color(0xFF1B1E2F)) {
                    screens.forEach { screen ->
                        NavigationBarItem(
                            label = { Text(screen.title) },
                            icon = { Icon(screen.icon, contentDescription = null) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.White,
                                indicatorColor = Color(0xFF3B82F6),
                                unselectedIconColor = Color.Gray
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("splash") { SplashScreen(navController) }
            composable("biblioteca") { BibliotecaScreen(navController, viewModel) }
            composable("historial") { HistorialScreen(navController, viewModel) }
            composable("perfil") { PerfilScreen(navController, viewModel) }
            composable("registro") { RegistroScreen(navController, viewModel) }
            composable(
                route = "detalle/{mangaId}",
                arguments = listOf(navArgument("mangaId") { type = NavType.IntType })
            ) { backStackEntry ->
                val mangaId = backStackEntry.arguments?.getInt("mangaId") ?: 0
                DetalleScreen(mangaId, navController, viewModel)
            }
        }
    }
}