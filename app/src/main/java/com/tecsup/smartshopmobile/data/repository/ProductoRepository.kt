package com.tecsup.smartshopmobile.data.repository

import com.tecsup.smartshopmobile.data.model.Producto
import com.tecsup.smartshopmobile.data.network.RetrofitClient

class ProductoRepository {

    suspend fun obtenerProductos(): List<Producto> {
        return RetrofitClient.api.getProductos()
    }

    // 🔹 NUEVO: obtener detalle de producto por ID
    suspend fun obtenerProductoPorId(id: Int): Producto {
        return RetrofitClient.api.getProductoPorId(id)
    }
}
