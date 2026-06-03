package ucne.edu.registroocupacionesv2.presentation.horasExtra

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import ucne.edu.registroocupacionesv2.domain.empleados.usecase.ObserveEmpleadoUseCase
import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras
import ucne.edu.registroocupacionesv2.domain.horasExtra.usecase.CalcularHorasExtraUseCase
import ucne.edu.registroocupacionesv2.domain.horasExtra.usecase.GetHorasExtraUseCase
import ucne.edu.registroocupacionesv2.domain.horasExtra.usecase.UpsertHorasExtrasUseCase
import ucne.edu.registroocupacionesv2.presentation.navigation.Screen
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class HorasExtraViewModel @Inject constructor(
    private val observeEmpleadoUseCase: ObserveEmpleadoUseCase,
    private val calcularHorasExtraUseCase: CalcularHorasExtraUseCase,
    private val upsertHorasExtrasUseCase: UpsertHorasExtrasUseCase,
    private val getHorasExtraUseCase: GetHorasExtraUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _state = MutableStateFlow(HorasExtraUiState())
    val state: StateFlow<HorasExtraUiState> = _state.asStateFlow()

    init {
        val id = savedStateHandle.toRoute<Screen.HorasExtra>().horasExtraId ?: 0

        viewModelScope.launch {
            observeEmpleadoUseCase().collectLatest { lista ->
                _state.update { it.copy(empleados = lista) }

                if (id > 0 && _state.value.empleadoSeleccionado == null) {
                    loadHorasExtra(id)
                }
            }
        }
    }

    fun loadHorasExtra(id: Int) {
        viewModelScope.launch {
            val calculoGuardado = getHorasExtraUseCase(id)

            if (calculoGuardado != null) {
                val empleado = _state.value.empleados.find { it.empleadoId == calculoGuardado.empleadoId }

                _state.update {
                    it.copy(
                        empleadoSeleccionado = empleado,
                        horasTrabajadas = calculoGuardado.horasTrabajadasSemanal.toString(),
                        horasNocturnas = calculoGuardado.horasNocturnasTrabajadas.toString(),
                        resultadoCalculo = calculoGuardado
                    )
                }
            }
        }
    }

    fun onEvent(event: HorasExtraUiEvent) {
        when (event) {
            is HorasExtraUiEvent.EmpleadoSeleccionado -> {
                _state.update { it.copy(empleadoSeleccionado = event.empleado) }
                recalcular()
            }
            is HorasExtraUiEvent.HorasChanged -> {
                _state.update { it.copy(horasTrabajadas = event.horas) }
                recalcular()
            }
            is HorasExtraUiEvent.HorasNocturnasChanged -> {
                _state.update { it.copy(horasNocturnas = event.horasNocturnas) }
                recalcular()
            }
            HorasExtraUiEvent.GuardarCalculo -> guardarCalculo()
            HorasExtraUiEvent.ClearMessage -> _state.update { it.copy(mensaje = null) }
        }
    }

    private fun recalcular() {
        val empleado = _state.value.empleadoSeleccionado
        val horas = _state.value.horasTrabajadas.toIntOrNull() ?: 0
        val nocturnas = _state.value.horasNocturnas.toIntOrNull() ?: 0

        if (empleado == null || horas <= 44) {
            _state.update { it.copy(resultadoCalculo = null) }
            return
        }

        val desglose = calcularHorasExtraUseCase(
            sueldoMensual = empleado.sueldo,
            horasTotales = horas,
            horasNocturnasTotales = nocturnas
        )

        val idActual = _state.value.resultadoCalculo?.horasExtraId ?: 0
        val fechaActual = _state.value.resultadoCalculo?.fechaCalculo ?: SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

        val resultado = HorasExtras(
            horasExtraId = idActual,
            empleadoId = empleado.empleadoId,
            fechaCalculo = fechaActual,
            horasTrabajadasSemanal = horas,
            horasNocturnasTrabajadas = nocturnas,
            tarifaHoraDiurna = desglose.tarifaHoraDiurna,
            tarifaHoraNocturna = desglose.tarifaHoraNocturna,
            horasExtrasDiurnas35 = desglose.horasExtrasDiurnas35,
            horasExtrasNocturnas35 = desglose.horasExtrasNocturnas35,
            horasExtrasDiurnas100 = desglose.horasExtrasDiurnas100,
            horasExtrasNocturnas100 = desglose.horasExtrasNocturnas100,
            pagoTotalExtra = desglose.pagoTotalExtra
        )

        _state.update { it.copy(resultadoCalculo = resultado) }
    }

    private fun guardarCalculo() {
        val resultado = _state.value.resultadoCalculo ?: return

        viewModelScope.launch {
            upsertHorasExtrasUseCase(resultado)

            _state.update {
                it.copy(
                    horasTrabajadas = "",
                    horasNocturnas = "",
                    resultadoCalculo = null,
                    empleadoSeleccionado = null,
                    mensaje = "Cálculo guardado exitosamente"
                )
            }
        }
    }
}