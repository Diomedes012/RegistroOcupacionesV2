package ucne.edu.registroocupacionesv2.domain.horasExtra.model

data class HorasExtras(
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
