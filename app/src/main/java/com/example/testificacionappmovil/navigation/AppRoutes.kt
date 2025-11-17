package com.example.testificacionappmovil.navigation

sealed class AppRoutes(val route: String) {
    object Login : AppRoutes("login")
    object Home : AppRoutes("home")
    object Versiculos : AppRoutes("versiculos")
    object Historias : AppRoutes("historias")
    object Oraciones : AppRoutes("oraciones")
    object Chat : AppRoutes("chat")
}