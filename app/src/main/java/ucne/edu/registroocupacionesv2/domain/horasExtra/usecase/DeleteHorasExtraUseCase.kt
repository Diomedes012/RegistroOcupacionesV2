package ucne.edu.registroocupacionesv2.domain.horasExtra.usecase

import ucne.edu.registroocupacionesv2.data.horasExtra.repository.HorasExtrasRepositoryImpl
import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras
import javax.inject.Inject

class DeleteHorasExtraUseCase @Inject constructor(
    private val repository: HorasExtrasRepositoryImpl
)
{
        suspend operator fun invoke(horasExtras: HorasExtras) {
        repository.delete(horasExtras)
    }
}