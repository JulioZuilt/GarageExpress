package com.example.garageexpress.data.repository

import com.example.garageexpress.data.local.Proveedor
import com.example.garageexpress.data.network.RetrofitInstance

class ProveedorRepository {
    private val listaLocal = mutableListOf(
        Proveedor("P001", "Repuestos Bosch Chile", "contacto@bosch-repuestos.cl", "+56912345678", "Filtros y Bujías"),
        Proveedor("P002", "Lubricantes y Aditivos S.A.", "ventas@lubricantes-sa.cl", "+56987654321", "Aceites y Fluidos"),
        Proveedor("P003", "Frenos y Suspensión Brembo", "pedidos@brembo-cl.com", "+56955554433", "Frenos y Pastillas"),
        Proveedor("P004", "Distribuidora General Automotriz", "contacto@distribuidora-auto.cl", "+56999887766", "General / Varios")
    )

    fun obtenerProveedores(): List<Proveedor> {
        return listaLocal
    }

    suspend fun sincronizarProveedoresAPI(): List<Proveedor> {
        return try {
            val apiProveedores = RetrofitInstance.api.getProveedores()
            val nuevos = apiProveedores.map { dto ->
                Proveedor(
                    id = "EXT-${dto.id}",
                    nombreComercial = dto.name,
                    correo = dto.email,
                    telefono = dto.phone,
                    categoriaSuministro = "Repuestos Varios (API)"
                )
            }
            nuevos.forEach { p ->
                if (listaLocal.none { it.id == p.id }) {
                    listaLocal.add(p)
                }
            }
            listaLocal
        } catch (e: Exception) {
            listaLocal
        }
    }

    fun buscarProveedorPorCategoria(categoria: String): Proveedor {
        val proveedores = obtenerProveedores()
        return proveedores.find { it.categoriaSuministro.contains(categoria, ignoreCase = true) }
            ?: proveedores.last()
    }
}
