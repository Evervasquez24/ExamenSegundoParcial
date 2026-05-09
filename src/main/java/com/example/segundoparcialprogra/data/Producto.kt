package com.example.segundoparcialprogra.data

import java.util.UUID
//estructura de la clase producto
data class Producto(
    val id: String = UUID.randomUUID().toString(),
    val nombre: String,
    val sku: String,
    val categoria: String,
    val precioVenta: Double,
    val precioCosto: Double,
    val stockActual: Int,
    val stockMinimo: Int
)