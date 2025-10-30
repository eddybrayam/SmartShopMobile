package com.tecsup.smartshopmobile.data.network

import com.tecsup.smartshopmobile.data.model.Producto
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Path

interface ApiService {

    @Headers(
        "Accept: application/json",
        "Content-Type: application/json"
    )
    @GET("products/")
    suspend fun getProductos(): List<Producto>

    // 🔹 NUEVO: obtener detalle de producto por ID
    @Headers(
        "Accept: application/json",
        "Content-Type: application/json"
    )
    @GET("products/{id}/")
    suspend fun getProductoPorId(@Path("id") id: Int): Producto
}
