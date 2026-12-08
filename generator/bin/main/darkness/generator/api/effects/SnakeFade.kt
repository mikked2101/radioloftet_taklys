package darkness.generator.api.effects

import darkness.generator.api.BulbSet

import java.awt.Color

class SnakeFade(
    private val bulbSet: BulbSet,
    private val color: Color,
    private val fadeDuration: Int = 20,
    private val speed: Float = 1f,
) : EffectBase() {
    override suspend fun run() {
        var skippedBulbs = 0f
        for (bulb in bulbSet) {
            rgbFade(bulb, color, fadeDuration)


            if (speed <= 1) {
                next((1/speed).toInt())
            }
            else if (skippedBulbs >= speed) {
                skippedBulbs = skippedBulbs - speed
                next()
            }
            else {
                skippedBulbs = skippedBulbs + 1
            }
        }
    }

    override fun toString() = "Effect faded snake on the ordered $bulbSet for color $color where each bulb uses $fadeDuration frames to fade in. $speed bulbs start fading every frame"
}
