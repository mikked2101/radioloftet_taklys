package darkness.generator.api.effects

import java.awt.Color
import darkness.generator.api.BulbSet
import darkness.generator.api.BulbRGB
import darkness.generator.api.BulbGroup
import kotlin.random.Random


class Regn(
    val bulbSet: BulbSet,
    val regnColor: Color,
    val backgroundColor: Color
) : EffectBase() {
    private fun verticalLine(bulbs: List<BulbRGB>, x: Float, tolerance: Float = 0.5f): List<BulbRGB> {
        // Returnerer alle pærer nær x-posisjon (vertikal linje)
        return bulbs.filter { Math.abs(it.position[0] - x) < tolerance }
            .sortedByDescending { it.position[1] }
    }
    override suspend fun run() {
    val allBulbs = bulbSet.toList()
    val xMin = allBulbs.minOfOrNull { it.position[0] } ?: 0f
    val xMax = allBulbs.maxOfOrNull { it.position[0] } ?: 1000f
    val nDrops = 30
    val tolerance = 0.3f
    val fadeDuration = 16
    val nextDelay = 4

        for (drop in 1..nDrops) {
            val x = Random.nextFloat() * (xMax - xMin) + xMin
            val line = verticalLine(allBulbs, x, tolerance)
            if (line.isNotEmpty()) {
                // Fade inn fra topp til bunn
                for (bulb in line) {
                    val group = BulbGroup(listOf(bulb))
                    val fadeIn = RGBFade(group, backgroundColor, regnColor, fadeDuration)
                    effect(fadeIn)
                    next(nextDelay)
                }
                // Fade ut fra topp til bunn
                for (bulb in line) {
                    val group = BulbGroup(listOf(bulb))
                    val fadeOut = RGBFade(group, regnColor, backgroundColor, fadeDuration)
                    effect(fadeOut)
                    next(nextDelay)
                }
            }
        }
    }
}
