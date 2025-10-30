package com.tecsup.smartshopmobile.data.model

data class Producto(
    val producto_id: Int,
    val marca: Int?,
    val categoria: Int?,
    val nombre: String,
    val descripcion: String?,
    val precio: String,             // Django lo devuelve como texto
    val stock: Int,
    val imagen_url: String?,
    val imagen_principal: String?,
    val activo: Boolean,
    val rating_avg: Double?,
    val rating_count: Int,
    val imagenes: List<String>?,
    val fecha_creacion: String?     // 👈 importante: estaba faltando este campo
)

data class Categoria(
    val id: Int,
    val nombre: String
)

data class Marca(
    val id: Int,
    val nombre: String
)
