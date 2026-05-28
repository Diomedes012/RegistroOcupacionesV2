package ucne.edu.registroocupacionesv2.presentation.horasExtra

import ucne.edu.registroocupacionesv2.domain.empleados.model.Empleado

sealed interface HorasExtraUiEvent {
    data class EmpleadoSeleccionado(val empleado: Empleado): HorasExtraUiEvent
    data class HorasChanged(val horas: String): HorasExtraUiEvent
    data class HorasNocturnasChanged(val horasNocturnas: String) : HorasExtraUiEvent
    data object GuardarCalculo: HorasExtraUiEvent
    data object ClearMessage: HorasExtraUiEvent
}