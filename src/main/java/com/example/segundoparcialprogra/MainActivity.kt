package com.example.segundoparcialprogra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.segundoparcialprogra.data.DetalleScreen
import com.example.segundoparcialprogra.data.InventarioScreen
import com.example.segundoparcialprogra.data.NuevoProductoScreen
import com.tu.paquete.InventarioViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val vm: InventarioViewModel = viewModel()

            NavHost(navController = navController, startDestination = "lista") {
                composable("lista") {
                    InventarioScreen(vm.listaProductos,
                        onAddClick = { navController.navigate("nuevo") },
                        onProductClick = { id -> navController.navigate("detalle/$id") })
                }
                composable("nuevo") {
                    NuevoProductoScreen(
                        onGuardar = { vm.agregarProducto(it); navController.popBackStack() },
                        onBack = { navController.popBackStack() })
                }
                composable(
                    "detalle/{id}",
                    arguments = listOf(navArgument("id") { type = NavType.StringType })
                ) { entry ->
                    val id = entry.arguments?.getString("id")
                    val prod = vm.listaProductos.find { it.id == id }
                    prod?.let {
                        DetalleScreen(it,
                            onStockChange = { amt -> vm.modificarStock(it.id, amt) },
                            onBack = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}