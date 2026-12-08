package darkness.generator.api.effects

import darkness.generator.api.BulbRGB
import darkness.generator.api.BulbSet

import java.awt.Color

class RGBFade(
    private val bulbSet: BulbSet,
    private val startColor: Color,
    private val endColor: Color,
    private val frames: Int
) : EffectBase() {
    override suspend fun run() {
        val deltaR = (endColor.red - startColor.red).toFloat() / frames.toFloat()
        val deltaG = (endColor.green - startColor.green).toFloat() / frames.toFloat()
        val deltaB = (endColor.blue - startColor.blue).toFloat() / frames.toFloat()
        val deltaA = (endColor.alpha - startColor.alpha) / frames.toFloat()

        var frame = 1
        while (frame <= frames && !isCancelled) {
            val red = startColor.red + (deltaR * frame).toInt()
            val green = startColor.green + (deltaG * frame).toInt()
            val blue = startColor.blue + (deltaB * frame).toInt()
            val alpha = startColor.alpha + (deltaA * frame).toInt()

            set(bulbSet, Color(red, green, blue, alpha))
            next()
            frame++
        }
    }

    override fun toString() = "Effect RGBFade on $bulbSet from color: $startColor to color: $endColor over $frames frames."
}
