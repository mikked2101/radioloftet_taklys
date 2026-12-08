package darkness.generator.api.effects

import java.awt.Color
import darkness.generator.api.BulbSet

class Blink(val bulbSet: BulbSet, val blinkFrames: Int = 2, val blinkColor: Color = Color(0, 0, 0),) : EffectBase() {
    override suspend fun run() {
        val originalColors = bulbSet.map { it.color } // [it.color for it in bulbSet]
        set(bulbSet, blinkColor)
        skip(blinkFrames)
        for ((bulb, color) in bulbSet.zip(originalColors)) {
            set(bulb, color)
        }
        next()
    }
}
