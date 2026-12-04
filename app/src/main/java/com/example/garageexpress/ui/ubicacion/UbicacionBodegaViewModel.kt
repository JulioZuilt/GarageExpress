package com.example.garageexpress.ui.ubicacion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.garageexpress.data.local.ProductoEntity
import com.example.garageexpress.data.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UbicacionBodegaViewModel(
    private val repo: ProductoRepository
) : ViewModel() {

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private val todos: StateFlow<List<ProductoEntity>> =
        repo.productos.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val productos: StateFlow<List<ProductoEntity>> =
        combine(todos, _busqueda) { lista, texto ->
            if (texto.isBlank()) {
                lista
            } else {
                lista.filter { p ->
                    p.nombre.contains(texto, ignoreCase = true) ||
                            p.codigo.contains(texto, ignoreCase = true) ||
                            p.ubicacion.contains(texto, ignoreCase = true) ||
                            p.categoria.contains(texto, ignoreCase = true)
                }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onBusquedaChange(text: String) {
        _busqueda.value = text
    }

    fun actualizarUbicacion(producto: ProductoEntity, nuevaUbicacion: String) {
        if (nuevaUbicacion.isBlank()) return
        viewModelScope.launch {
            val actualizado = producto.copy(ubicacion = nuevaUbicacion.trim())
            repo.actualizar(actualizado)
        }
    }

    class Factory(private val repo: ProductoRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return UbicacionBodegaViewModel(repo) as T
        }
    }
}
