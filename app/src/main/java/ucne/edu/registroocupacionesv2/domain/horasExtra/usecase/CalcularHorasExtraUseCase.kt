package ucne.edu.registroocupacionesv2.domain.horasExtra.usecase

import javax.inject.Inject

data class DesgloseHorasExtra(
    val tarifaHoraDiurna: Double,
    val tarifaHoraNocturna: Double,
    val horasExtrasDiurnas35: Int,
    val horasExtrasNocturnas35: Int,
    val horasExtrasDiurnas100: Int,
    val horasExtrasNocturnas100: Int,
    val pagoTotalExtra: Double
)

class CalcularHorasExtraUseCase @Inject constructor()
{
    operator fun invoke(sueldoMensual: Double, horasTotales: Int, horasNocturnasTotales: Int): DesgloseHorasExtra{

        val tarifaDiurna = (sueldoMensual / 23.83) / 8.0
        val tarifaNocturna = tarifaDiurna * 1.15

        val horasNormales =
            if (horasTotales > 44) 44
            else horasTotales

        val horasExtraTotales = horasTotales - horasNormales

        if (horasExtraTotales <= 0) {
            return DesgloseHorasExtra(tarifaDiurna, tarifaNocturna, 0, 0, 0, 0, 0.0)
        }

        val extrasNocturnas =
            if (horasNocturnasTotales > horasExtraTotales) horasExtraTotales
            else horasNocturnasTotales

        val extrasDiurnas = horasExtraTotales - extrasNocturnas

        var cupo35 = 24

        val nocturnas35 =
            if (extrasNocturnas <= cupo35) extrasNocturnas
            else cupo35
        cupo35 -= nocturnas35

        val diurnas35 =
            if (extrasDiurnas <= cupo35) extrasDiurnas
            else cupo35

        val nocturnas100 = extrasNocturnas - nocturnas35
        val diurnas100 = extrasDiurnas - diurnas35

        val pagoNocturnas35 = nocturnas35 * (tarifaNocturna * 1.35)
        val pagoDiurnas35 = diurnas35 * (tarifaDiurna * 1.35)
        val pagoNocturnas100 = nocturnas100 * (tarifaNocturna * 2.0)
        val pagoDiurnas100 = diurnas100 * (tarifaDiurna * 2.0)

        val granTotal = pagoNocturnas35 + pagoDiurnas35 + pagoNocturnas100 + pagoDiurnas100

        return DesgloseHorasExtra(
            tarifaHoraDiurna = tarifaDiurna,
            tarifaHoraNocturna = tarifaNocturna,
            horasExtrasDiurnas35 = diurnas35,
            horasExtrasNocturnas35 = nocturnas35,
            horasExtrasDiurnas100 = diurnas100,
            horasExtrasNocturnas100 = nocturnas100,
            pagoTotalExtra = granTotal
        )
    }
}
