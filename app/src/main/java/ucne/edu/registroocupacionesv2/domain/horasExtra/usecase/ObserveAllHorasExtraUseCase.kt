package ucne.edu.registroocupacionesv2.domain.horasExtra.usecase

import kotlinx.coroutines.flow.Flow
import ucne.edu.registroocupacionesv2.data.horasExtra.repository.HorasExtrasRepositoryImpl
import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras
import javax.inject.Inject

class ObserveAllHorasExtraUseCase @Inject constructor(
    private val repository: HorasExtrasRepositoryImpl
)
{
    operator fun invoke(): Flow<List<HorasExtras>>
    {
        return  repository.observeAll()
    }
}