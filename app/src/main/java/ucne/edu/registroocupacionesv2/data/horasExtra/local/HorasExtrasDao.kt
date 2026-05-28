package ucne.edu.registroocupacionesv2.data.horasExtra.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface HorasExtrasDao {
    @Query("SELECT * FROM horasExtra")
    fun observeAll(): Flow<List<HorasExtraEntity>>

    @Upsert
    suspend fun upsert(horasExtra: HorasExtraEntity)

    @Delete
    suspend fun delete(horasExtra: HorasExtraEntity)

    @Query("SELECT * FROM horasExtra WHERE horasExtraId = :id")
    suspend fun getById(id: Int): HorasExtraEntity?

    @Query("SELECT * FROM horasExtra WHERE empleadoId = :empleadoId ORDER BY horasExtraId DESC")
    fun observeByEmpleadoId(empleadoId: Int): Flow<List<HorasExtraEntity>>
}