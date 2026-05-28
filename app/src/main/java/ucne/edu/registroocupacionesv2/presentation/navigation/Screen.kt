package ucne.edu.registroocupacionesv2.presentation.navigation

import kotlinx.serialization.Serializable

sealed class
Screen {
    @Serializable
    data object EmpleadoList : Screen()

    @Serializable
    data class EmpleadoForm(val empleadoId: Int = 0) : Screen()

    @Serializable
    data object OcupacionList : Screen()

    @Serializable
    data class OcupacionForm(val ocupacionId: Int = 0): Screen()

    @Serializable
    data class HorasExtra(val horasExtraId: Int? = null) : Screen()
    @Serializable
    data object HorasExtraList : Screen()
}