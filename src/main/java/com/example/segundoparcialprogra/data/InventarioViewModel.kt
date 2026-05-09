package com.tu.paquete

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.segundoparcialprogra.data.Producto

class InventarioViewModel : ViewModel() {
    // lista de inicial productos
    val listaProductos = mutableStateListOf(
        Producto(
            nombre = "Laptop HP 15\"",
            sku = "SKU-001",
            categoria = "Electrónica",
            precioVenta = 4500.0,
            precioCosto = 3200.0,
            stockActual = 24,
            stockMinimo = 5
        ),
        Producto(nombre = "Samsung A54", sku = "SKU-002", categoria = "Electrónica", precioVenta = 2800.0, precioCosto = 2100.0, stockActual = 10, stockMinimo = 3)
    )

    fun agregarProducto(producto: Producto) {
        listaProductos.add(producto)
    }

    fun modificarStock(id: String, cantidad: Int) {
        val index = listaProductos.indexOfFirst { it.id == id }
        if (index != -1) {
            val p = listaProductos[index]
            val nuevoStock = (p.stockActual + cantidad).coerceAtLeast(0)
            listaProductos[index] = p.copy(stockActual = nuevoStock)
        }
    }
}