package ucne.edu.registroocupacionesv2.presentation.horasExtra.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ucne.edu.registroocupacionesv2.domain.horasExtra.usecase.DeleteHorasExtraUseCase
import ucne.edu.registroocupacionesv2.domain.horasExtra.usecase.ObserveAllHorasExtraUseCase
import javax.inject.Inject


@HiltViewModel
class HorasExtraListViewModel @Inject constructor(
    private val observeAllHorasExtraUseCase: ObserveAllHorasExtraUseCase,
    private val deleteHorasExtraUseCase: DeleteHorasExtraUseCase
): ViewModel()
{
    private val _state = MutableStateFlow(HorasExtraListUiState())
    val state: StateFlow<HorasExtraListUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            observeAllHorasExtraUseCase().collectLatest { lista ->
                _state.update { it.copy(horasExtra = lista) }
            }
        }
    }

    fun onEvent(event: HorasExtraListUiEvent)
    {
        when(event)
        {
            is HorasExtraListUiEvent.DeleteHorasExtra -> {
                viewModelScope.launch {
                    deleteHorasExtraUseCase(event.horasExtra)
                }
            }
        }
    }

}