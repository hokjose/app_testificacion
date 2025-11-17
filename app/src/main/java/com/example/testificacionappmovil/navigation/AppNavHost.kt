package com.example.testificacionappmovil.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.testificacionappmovil.login.LoginScreen
import com.example.testificacionappmovil.home.HomeScreen
import com.example.testificacionappmovil.versiculos.VersiculosScreen   // 👈 DEBE EXISTIR ESTE PACKAGE
import com.example.testificacionappmovil.historias.HistoriasScreen
import com.example.testificacionappmovil.oraciones.OracionesScreen   // 👈 asegúrate que NO se llame "horaciones"
import com.example.testificacionappmovil.chat.ChatScreen

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Login.route
    ) {

        composable(AppRoutes.Login.route) {
            LoginScreen(navController)
        }

        composable(AppRoutes.Home.route) {
            HomeScreen(navController)
        }

        composable(AppRoutes.Versiculos.route) {
            VersiculosScreen(navController)
        }

        composable(AppRoutes.Historias.route) {
            HistoriasScreen(navController)
        }

        composable(AppRoutes.Oraciones.route) {
            OracionesScreen(navController)
        }

        composable(AppRoutes.Chat.route) {
            ChatScreen(navController)
        }
    }
}