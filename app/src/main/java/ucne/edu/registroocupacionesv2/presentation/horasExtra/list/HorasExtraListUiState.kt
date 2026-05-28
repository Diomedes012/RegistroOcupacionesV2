package ucne.edu.registroocupacionesv2.presentation.horasExtra.list

import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras

data class HorasExtraListUiState(
    val horasExtra: List<HorasExtras> = emptyList()
)
