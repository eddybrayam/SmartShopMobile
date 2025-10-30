package com.tecsup.smartshopmobile.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.smartshopmobile.data.model.Producto
import com.tecsup.smartshopmobile.data.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductoViewModel : ViewModel() {

    private val repository = ProductoRepository()

    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun cargarProductos() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val lista = repository.obtenerProductos()
                Log.d("API_DEBUG", "Productos cargados: ${lista.size}")
                _productos.value = lista
            } catch (e: Exception) {
                Log.e("API_DEBUG", "Error al cargar productos", e)
            } finally {
                _isLoading.value = false
            }
        }
    }
    suspend fun obtenerProductoPorId(id: Int): Producto? {
        return try {
            repository.obtenerProductoPorId(id)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

}

