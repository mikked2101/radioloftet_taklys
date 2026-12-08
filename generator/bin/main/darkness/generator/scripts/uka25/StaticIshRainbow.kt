package darkness.generator.scripts.uka25

import darkness.generator.api.effects.PointRainbow
import java.awt.Color
import kotlin.math.sin

class StaticIshRainbow : BaseScript() {
    override suspend fun run() {
        super.run()

        val pointRainbow = PointRainbow(allBulbs, floatArrayOf(xCenter, yCenter), 4f)

        // Turn off the brightness, and start fading in
        pointRainbow.brightness = 0.0f
        effect(pointRainbow)

        next()
        for (frame in 1..30) {
            pointRainbow.brightness = 0.4f * frame / 30.0f
            next()
        }

        // Start moving the center point around
        for (frame in 0 until 30 * 10) {
            val y = yCenter + 0.5f * sin(frame * 0.06).toFloat()
            val x = xCenter + 6f * sin(frame * 0.004).toFloat()
            pointRainbow.setCenterPos(x, y)

            // Fade back to black
            val fadeDuration = 60
            if (frame > 30*10 - fadeDuration) {
                pointRainbow.brightness = pointRainbow.brightness*(1.0f - (frame - (30*10 - fadeDuration)) / fadeDuration.toFloat())
            }
            next()
        }

        pointRainbow.cancel()
        pointRainbow.brightness = 0.0f
        set(allBulbsGroup, Color.BLACK)
        skip(10)
    }
}
