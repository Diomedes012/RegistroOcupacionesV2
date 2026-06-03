package ucne.edu.registroocupacionesv2.presentation.horasExtra

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HorasExtraScreen(
    horasExtraId: Int,
    viewModel: HorasExtraViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
)
{
    val state by viewModel.state.collectAsStateWithLifecycle()
    var expandedDropdown by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(horasExtraId)
    {
        viewModel.loadHorasExtra(horasExtraId)
    }

    LaunchedEffect(state.mensaje) {
        state.mensaje?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.onEvent(HorasExtraUiEvent.ClearMessage)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = { TopAppBar(title = { Text("Cálculo Horas Extras") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ExposedDropdownMenuBox(
                expanded = expandedDropdown,
                onExpandedChange = { expandedDropdown = !expandedDropdown },
            ) {
                OutlinedTextField(
                    value = state.empleadoSeleccionado?.nombres ?: "Seleccione un empleado",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Empleado") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedDropdown) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = expandedDropdown,
                    onDismissRequest = { expandedDropdown = false }
                ) {
                    state.empleados.forEach { empleado ->
                        DropdownMenuItem(
                            text = { Text("${empleado.nombres} - Sueldo: $${empleado.sueldo}") },
                            onClick = {
                                viewModel.onEvent(HorasExtraUiEvent.EmpleadoSeleccionado(empleado))
                                expandedDropdown = false
                            }
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = state.horasTrabajadas,
                    onValueChange = { viewModel.onEvent(HorasExtraUiEvent.HorasChanged(it)) },
                    label = { Text("Horas Totales") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )

                OutlinedTextField(
                    value = state.horasNocturnas,
                    onValueChange = { viewModel.onEvent(HorasExtraUiEvent.HorasNocturnasChanged(it)) },
                    label = { Text("Horas Nocturnas") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }

            state.resultadoCalculo?.let { calculo ->
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Desglose Legal (Art. 204)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                        Text("Tarifa Diurna: $${String.format("%.2f", calculo.tarifaHoraDiurna)} /h")
                        Text("Tarifa Nocturna: $${String.format("%.2f", calculo.tarifaHoraNocturna)} /h (+15%)")

                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Extras al 35% (Máx 24h)", fontWeight = FontWeight.SemiBold)
                        if(calculo.horasExtrasDiurnas35 > 0) Text("• Diurnas: ${calculo.horasExtrasDiurnas35}h")
                        if(calculo.horasExtrasNocturnas35 > 0) Text("• Nocturnas: ${calculo.horasExtrasNocturnas35}h")

                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Extras al 100% (Sobre 68h)", fontWeight = FontWeight.SemiBold)
                        if(calculo.horasExtrasDiurnas100 > 0) Text("• Diurnas: ${calculo.horasExtrasDiurnas100}h")
                        if(calculo.horasExtrasNocturnas100 > 0) Text("• Nocturnas: ${calculo.horasExtrasNocturnas100}h")

                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                        Text(
                            text = "A Pagar Extra: $${String.format("%.2f", calculo.pagoTotalExtra)}",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Button(
                    onClick = { viewModel.onEvent(HorasExtraUiEvent.GuardarCalculo) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Guardar Cálculo")
                }
            } ?: run {
                val horas = state.horasTrabajadas.toIntOrNull() ?: 0
                if (state.horasTrabajadas.isNotEmpty() && horas <= 44) {
                    Text(
                        text = "Jornada ordinaria (No hay horas extras).",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}