package com.tecsup.smartshopmobile.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.tecsup.smartshopmobile.data.model.Producto

class CarritoViewModel : ViewModel() {

    // Lista observable de productos en el carrito
    private val _carrito = mutableStateListOf<Producto>()
    val carrito: List<Producto> get() = _carrito

    // 🔹 Agrega un producto solo si no está ya en el carrito
    fun agregarProducto(producto: Producto) {
        if (!_carrito.any { it.producto_id == producto.producto_id }) {
            _carrito.add(producto)
        }
    }

    // 🔹 Elimina un producto específico del carrito
    fun eliminarProducto(producto: Producto) {
        _carrito.removeAll { it.producto_id == producto.producto_id }
    }

    // 🔹 Vacía completamente el carrito
    fun vaciarCarrito() {
        _carrito.clear()
    }

    // 🔹 Calcula el total del carrito (conversión de String a Double)
    fun obtenerTotal(): Double {
        return _carrito.sumOf {
            it.precio.toDoubleOrNull() ?: 0.0
        }
    }
}
