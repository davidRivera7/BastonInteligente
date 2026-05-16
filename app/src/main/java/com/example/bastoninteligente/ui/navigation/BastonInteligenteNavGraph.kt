package com.example.bastoninteligente.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bastoninteligente.ui.home.InicioSesionDestination
import com.example.bastoninteligente.ui.home.InicioSesionScreen
import com.example.bastoninteligente.ui.home.MenuDestination
import com.example.bastoninteligente.ui.home.MenuScreen

@Composable
fun BastonInteligenteNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = InicioSesionDestination.ruta,
        modifier = modifier
    ) {
        composable(route = InicioSesionDestination.ruta) {
            InicioSesionScreen(
                navegarA_Menu = { navController.navigate(MenuDestination.ruta) }
            )
        }
        composable(route = MenuDestination.ruta) {
            MenuScreen()
        }
    }
}
