package com.example.segundoparcialprogra.data

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventarioScreen(productos: List<Producto>, onAddClick: () -> Unit, onProductClick: (String) -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Inventario") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) { Icon(Icons.Default.Add, "Nuevo") }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(productos) { prod ->
                ListItem(
                    headlineContent = { Text(prod.nombre, fontWeight = FontWeight.Bold) },
                    supportingContent = { Text("${prod.sku} | Stock: ${prod.stockActual}") },
                    trailingContent = { Text("Q${prod.precioVenta}", color = Color(0xFF2E7D32)) },
                    modifier = Modifier.clickable { onProductClick(prod.id) }
                )
                HorizontalDivider()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevoProductoScreen(onGuardar: (Producto) -> Unit, onBack: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var sku by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Nuevo Producto") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) } })
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp).fillMaxSize(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre del producto") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = sku, onValueChange = { sku = it }, label = { Text("SKU / Código") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = categoria, onValueChange = { categoria = it }, label = { Text("Categoria") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = precio, onValueChange = { precio = it }, label = { Text("Precio Venta") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = stock, onValueChange = { stock = it }, label = { Text("Stock Inicial") }, modifier = Modifier.fillMaxWidth())

            Button(
                onClick = {
                    onGuardar(Producto(nombre = nombre, sku = sku, categoria = categoria,
                        precioVenta = precio.toDoubleOrNull() ?: 0.0, precioCosto = 0.0,
                        stockActual = stock.toIntOrNull() ?: 0, stockMinimo = 1))
                },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) { Text("GUARDAR PRODUCTO") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(producto: Producto, onStockChange: (Int) -> Unit, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Detalle") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) } })
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(20.dp)) {
            Text(producto.nombre, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("Categoría: ${producto.categoria}", color = Color.Gray)
            Spacer(Modifier.height(20.dp))
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Stock Actual: ${producto.stockActual}", fontSize = 20.sp)
                    Text("Precio: Q${producto.precioVenta}")
                }
            }
            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = { onStockChange(1) }, modifier = Modifier.weight(1f)) { Text("+ Agregar") }
                Button(onClick = { onStockChange(-1) }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)) { Text("Retirar") }
            }
        }
    }
}