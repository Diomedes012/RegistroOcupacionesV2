package ucne.edu.registroocupacionesv2.data.horasExtra.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ucne.edu.registroocupacionesv2.data.horasExtra.local.HorasExtraEntity
import ucne.edu.registroocupacionesv2.data.horasExtra.local.HorasExtrasDao
import ucne.edu.registroocupacionesv2.data.horasExtra.mapper.toDomain
import ucne.edu.registroocupacionesv2.data.horasExtra.mapper.toEntity
import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras
import ucne.edu.registroocupacionesv2.domain.horasExtra.repository.HorasExtrasRepository
import javax.inject.Inject


class HorasExtrasRepositoryImpl @Inject constructor(
    private val dao: HorasExtrasDao
): HorasExtrasRepository
{
    override suspend fun save(horasExtras: HorasExtras) {
        dao.upsert(horasExtras.toEntity())
    }

    override suspend fun delete(horasExtras: HorasExtras) {
        dao.delete(horasExtras.toEntity())
    }

    override fun observeByEmpleado(empleadoId: Int): Flow<List<HorasExtras>> {
        return dao.observeByEmpleadoId(empleadoId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun observeAll(): Flow<List<HorasExtras>> {
        return dao.observeAll().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getById(id: Int): HorasExtras? {
        return dao.getById(id)?.toDomain()
    }
}