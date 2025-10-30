package com.tecsup.smartshopmobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tecsup.smartshopmobile.ui.view.*
import com.tecsup.smartshopmobile.ui.viewmodel.CarritoViewModel

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    carritoViewModel: CarritoViewModel // 👈 ahora sí se recibe el parámetro
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        // 🏠 Lista de productos
        composable("home") {
            ProductosScreen(
                navController = navController,
                carritoViewModel = carritoViewModel
            )
        }

        // 🛒 Carrito
        composable("cart") {
            CarritoScreen(carritoViewModel = carritoViewModel)
        }

        composable("profile") {
            LoginScreen(navController = navController)
        }




        // 🔍 Detalle de producto
        composable("productDetail/{productoId}") { backStackEntry ->
            val productoId = backStackEntry.arguments?.getString("productoId")?.toIntOrNull()
            if (productoId != null) {
                DetalleProductoScreen(
                    productoId = productoId,
                    navController = navController,
                    carritoViewModel = carritoViewModel
                )
            }
        }
    }
}
