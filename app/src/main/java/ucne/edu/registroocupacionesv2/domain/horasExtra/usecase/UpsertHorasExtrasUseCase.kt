package ucne.edu.registroocupacionesv2.domain.horasExtra.usecase

import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras
import ucne.edu.registroocupacionesv2.domain.horasExtra.repository.HorasExtrasRepository
import javax.inject.Inject

class UpsertHorasExtrasUseCase @Inject constructor(private val repository: HorasExtrasRepository)
{
    suspend operator fun invoke(horasExtra: HorasExtras)
    {
        repository.save(horasExtra)
    }
}