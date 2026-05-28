package ucne.edu.registroocupacionesv2.data.horasExtra.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import ucne.edu.registroocupacionesv2.data.empleados.local.EmpleadoEntity

@Entity(
    tableName = "horasExtra",
    foreignKeys = [
        ForeignKey(
            entity = EmpleadoEntity::class,
            parentColumns = ["empleadoId"],
            childColumns = ["empleadoId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)

data class HorasExtraEntity(
    @PrimaryKey(autoGenerate = true)
    val horasExtraId: Int = 0,
    val empleadoId: Int,
    val fechaCalculo: String,
    val horasTrabajadasSemanal: Int,
    val horasNocturnasTrabajadas: Int,

    val tarifaHoraDiurna: Double,
    val tarifaHoraNocturna: Double,

    val horasExtrasDiurnas35: Int,
    val horasExtrasNocturnas35: Int,

    val horasExtrasDiurnas100: Int,
    val horasExtrasNocturnas100: Int,

    val pagoTotalExtra: Double
)