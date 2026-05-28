package ucne.edu.registroocupacionesv2.presentation.horasExtra.list

import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras

sealed interface HorasExtraListUiEvent {
    data class DeleteHorasExtra(val horasExtra: HorasExtras): HorasExtraListUiEvent
}