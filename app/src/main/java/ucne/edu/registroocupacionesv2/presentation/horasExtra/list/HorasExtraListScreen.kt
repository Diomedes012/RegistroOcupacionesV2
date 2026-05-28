package ucne.edu.registroocupacionesv2.presentation.horasExtra.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HorasExtraListScreen(
    onAddHorasExtra: () -> Unit,
    onEditHorasExtra: (Int) -> Unit,
    viewModel: HorasExtraListViewModel = hiltViewModel()
)
{
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Historial de Horas Extras") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddHorasExtra) {
                Icon(Icons.Default.Add, contentDescription = "Calcular nuevas horas")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.horasExtra) { calculo ->
                ElevatedCard(modifier = Modifier.fillMaxWidth(), onClick = {onEditHorasExtra(calculo.horasExtraId)}) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Fecha: ${calculo.fechaCalculo}", fontWeight = FontWeight.Bold)
                        Text("Empleado ID: ${calculo.empleadoId}")
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Horas Totales: ${calculo.horasTrabajadasSemanal}h (${calculo.horasNocturnasTrabajadas}h nocturnas)")
                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                        Text(
                            text = "Total Extra Pagado: $${String.format("%.2f", calculo.pagoTotalExtra)}",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}