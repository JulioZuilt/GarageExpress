package com.example.garageexpress.ui.producto

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovimientoScreen(
    navController: NavController,
    vm: MovimientoViewModel,
    productoId: Int
) {
    LaunchedEffect(productoId) { vm.cargarProducto(productoId) }

    val state by vm.uiState.collectAsState()
    var productoExpandido by remember { mutableStateOf(false) }
    var tipoExpandido by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro de Movimiento") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                "Registrar Operación de Inventario",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            // Dropdown para Seleccionar Producto
            ExposedDropdownMenuBox(
                expanded = productoExpandido,
                onExpandedChange = { productoExpandido = !productoExpandido }
            ) {
                val producto = state.producto
                val textoProducto = if (producto != null)
                    "${producto.codigo} - ${producto.nombre} (Stock: ${producto.cantidad})"
                else if (state.listaProductos.isEmpty())
                    "No hay productos en inventario"
                else
                    "Seleccionar producto..."

                OutlinedTextField(
                    value = textoProducto,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Producto *") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = productoExpandido)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = productoExpandido,
                    onDismissRequest = { productoExpandido = false }
                ) {
                    if (state.listaProductos.isEmpty()) {
                        DropdownMenuItem(
                            text = { Text("No existen productos registrados") },
                            onClick = { productoExpandido = false }
                        )
                    } else {
                        state.listaProductos.forEach { p ->
                            DropdownMenuItem(
                                text = { Text("${p.codigo} - ${p.nombre} (Stock actual: ${p.cantidad})") },
                                onClick = {
                                    vm.onProductoSeleccionado(p)
                                    productoExpandido = false
                                }
                            )
                        }
                    }
                }
            }

            // Detalles del producto seleccionado
            if (state.producto != null) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            "Detalles del Producto",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Categoría: ${state.producto!!.categoria} | Ubicación: ${state.producto!!.ubicacion}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            "Stock actual: ${state.producto!!.cantidad} unidades | Precio: $${state.producto!!.precio}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Tipo de Operación
            ExposedDropdownMenuBox(
                expanded = tipoExpandido,
                onExpandedChange = { tipoExpandido = !tipoExpandido }
            ) {
                OutlinedTextField(
                    value = state.tipo.etiqueta,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo de Operación") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = tipoExpandido)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = tipoExpandido,
                    onDismissRequest = { tipoExpandido = false }
                ) {
                    TipoOperacion.values().forEach { tipo ->
                        DropdownMenuItem(
                            text = { Text(tipo.etiqueta) },
                            onClick = {
                                vm.onTipoChange(tipo)
                                tipoExpandido = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = state.cantidad,
                onValueChange = vm::onCantidadChange,
                label = { Text("Cantidad *") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = state.cantidadError != null,
                supportingText = { state.cantidadError?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )

            if (state.mensajeExito != null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        state.mensajeExito ?: "",
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            Button(
                onClick = { vm.registrar() },
                enabled = !state.registrando && state.producto != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (state.registrando) "REGISTRANDO..." else "REGISTRAR OPERACIÓN")
            }
        }
    }
}
