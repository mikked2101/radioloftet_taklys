package darkness.generator.api.effects

import java.awt.Color
import darkness.generator.api.BulbSet

class PeriodicBlink(
        val bulbSet: BulbSet,
        val durationFrames: Int,
        val periodFrames: Int = 2,
        val blinkColor: Color = Color(0, 0, 0)
        ) : EffectBase() {
    override suspend fun run() {
        // Blinks bulbs periodically until duration is reached
        val totalBlinks = durationFrames / (periodFrames + 1)

        for (i in 0 until totalBlinks) {
            effect(Blink(bulbSet, periodFrames, blinkColor))
            skip(periodFrames+1)
        }

        skip(totalBlinks % (periodFrames + 1))
    }
}
