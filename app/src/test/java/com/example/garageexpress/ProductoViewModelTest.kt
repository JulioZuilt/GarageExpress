package com.example.garageexpress

import com.example.garageexpress.data.local.ProductoEntity
import com.example.garageexpress.data.repository.ProductoRepository
import com.example.garageexpress.ui.producto.ProductoViewModel
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class ProductoViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository: ProductoRepository
    private lateinit var viewModel: ProductoViewModel

    @Before
    fun setUp() {
        repository = mockk(relaxed = true)

        val flowVacio = MutableStateFlow<List<ProductoEntity>>(emptyList())
        every { repository.productos } returns flowVacio

        viewModel = ProductoViewModel(repository)
    }

    @Test
    fun `guardar con campos vacios actualiza los errores de formState`() = runTest {
        viewModel.guardar {}

        val estado = viewModel.formState.value
        assertEquals("El codigo es obligatorio", estado.codigoError)
        assertEquals("El nombre es obligatorio", estado.nombreError)
        assertEquals("La categoria es obligatoria", estado.categoriaError)
        assertEquals("El precio es obligatorio", estado.precioError)
        assertEquals("La cantidad es obligatoria", estado.cantidadError)
        assertEquals("El stock minimo es obligatorio", estado.stockMinimoError)
        assertEquals("La ubicacion es obligatoria", estado.ubicacionError)
    }

    @Test
    fun `guardar con campos validos llama a insertar y actualiza estado`() = runTest {
        viewModel.onCodigoChange("P001")
        viewModel.onNombreChange("Bujía Bosch")
        viewModel.onCategoriaChange("Filtros")
        viewModel.onUbicacionChange("Estante 1")
        viewModel.onPrecioChange("15000")
        viewModel.onCantidadChange("10")
        viewModel.onStockMinimoChange("5")

        viewModel.guardar {}

        coVerify(exactly = 1) { repository.insertar(any()) }
        assertTrue(viewModel.formState.value.guardadoExitosamente)
    }

    @Test
    fun `eliminar producto llama a eliminar en repository`() = runTest {
        val producto = ProductoEntity(
            id = 1,
            codigo = "P001",
            nombre = "Aceite 5W30",
            categoria = "Aceites",
            ubicacion = "Bodega A",
            precio = 12000,
            cantidad = 8,
            stockMinimo = 3
        )

        viewModel.eliminar(producto)

        coVerify(exactly = 1) { repository.eliminar(producto) }
    }
}
