package ucne.edu.registroocupacionesv2.presentation.horasExtra

import ucne.edu.registroocupacionesv2.domain.empleados.model.Empleado
import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras

data class HorasExtraUiState(
    val empleados: List<Empleado> = emptyList(),
    val empleadoSeleccionado: Empleado? = null,
    val horasTrabajadas: String = "",
    val horasNocturnas: String = "",
    val resultadoCalculo: HorasExtras? = null,
    val mensaje: String? = null
)
