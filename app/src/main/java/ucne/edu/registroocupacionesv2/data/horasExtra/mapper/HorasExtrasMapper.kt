package ucne.edu.registroocupacionesv2.data.horasExtra.mapper

import ucne.edu.registroocupacionesv2.data.horasExtra.local.HorasExtraEntity
import ucne.edu.registroocupacionesv2.domain.horasExtra.model.HorasExtras

fun HorasExtraEntity.toDomain() = HorasExtras(
    horasExtraId = horasExtraId,
    empleadoId = empleadoId,
    fechaCalculo = fechaCalculo,
    horasTrabajadasSemanal = horasTrabajadasSemanal,
    horasNocturnasTrabajadas = horasNocturnasTrabajadas,
    tarifaHoraDiurna = tarifaHoraDiurna,
    tarifaHoraNocturna = tarifaHoraNocturna,
    horasExtrasDiurnas35 = horasExtrasDiurnas35,
    horasExtrasNocturnas35 = horasExtrasNocturnas35,
    horasExtrasDiurnas100 = horasExtrasDiurnas100,
    horasExtrasNocturnas100 = horasExtrasNocturnas100,
    pagoTotalExtra = pagoTotalExtra
)

fun HorasExtras.toEntity() = HorasExtraEntity(
    horasExtraId = horasExtraId,
    empleadoId = empleadoId,
    fechaCalculo = fechaCalculo,
    horasTrabajadasSemanal = horasTrabajadasSemanal,
    horasNocturnasTrabajadas = horasNocturnasTrabajadas,
    tarifaHoraDiurna = tarifaHoraDiurna,
    tarifaHoraNocturna = tarifaHoraNocturna,
    horasExtrasDiurnas35 = horasExtrasDiurnas35,
    horasExtrasNocturnas35 = horasExtrasNocturnas35,
    horasExtrasDiurnas100 = horasExtrasDiurnas100,
    horasExtrasNocturnas100 = horasExtrasNocturnas100,
    pagoTotalExtra = pagoTotalExtra
)