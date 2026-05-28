package ucne.edu.registroocupacionesv2.domain.horasExtra.repository

import kotlinx.coroutines.flow.Flow
import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras

interface HorasExtrasRepository {
    suspend fun save(horasExtra: HorasExtras)
    suspend fun delete(horasExtra: HorasExtras)
    fun observeByEmpleado(empleadoId: Int): Flow<List<HorasExtras>>
    fun observeAll(): Flow<List<HorasExtras>>

    suspend fun getById(id: Int): HorasExtras?
}