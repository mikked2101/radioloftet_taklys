package darkness.generator.scripts.uka25

import darkness.generator.api.BulbGroup
import darkness.generator.api.BulbRGB
import darkness.generator.api.effects.FanScroll
import darkness.generator.api.effects.Hold
import darkness.generator.api.effects.RGBFade
import darkness.generator.api.effects.SnakeFade
import darkness.generator.api.effects.Spinner


import java.awt.Color

/**
 * A sequence to stress test the transparent-effects feature.
 * It consists of a color fading inn and out from fully transparent to half transparent,
 * as well as to spinners at different locations.
*/
class TestTransparancy: BaseScript() {
    override suspend fun run() {
        super.run()

        val period = 100
        val reps = 10
        val totalTime = period * reps
        val spinnerTimeOffset = (0.15*period).toInt()

        set(allBulbsGroup, Color(10,10,10))

        val hold = Hold(allBulbsGroup, Color(0, 0, 255), totalTime)
        hold.priority = 0


        // A couple of spinners
        val posX = allBulbs.maxOf { it.x } - 10f
        val posY = allBulbs.maxOf { it.y } - 10f
        val backColor = Color(255, 0, 255, 0)
        val armColor = Color(0, 255, 0, 255)
        val nRotations = reps.toFloat()

        val spinnerTop = Spinner(
            allBulbsGroup,
            floatArrayOf(posX, posY, 0.0f),
            backColor,
            armColor,
            width = 0.2f,
            nRotations = nRotations,
            period = totalTime - spinnerTimeOffset
        )
        spinnerTop.priority = 10

        val spinnerBottom = Spinner(
            allBulbsGroup,
            floatArrayOf(-posX, -posY, 0.0f),
            backColor,
            armColor,
            width = 0.2f,
            nRotations = nRotations,
            period = totalTime
        )
        spinnerBottom.priority = 11

        val fadeIn = RGBFade(allBulbsGroup,
            Color(255, 0, 0, 0),
            Color(255, 0, 0, 150),
            period)
        fadeIn.priority = 20

        val fadeOut = RGBFade(allBulbsGroup,
            Color(255, 0, 0, 150),
            Color(255, 0, 0, 0),
            period)
        fadeOut.priority = 20

        effect(hold)
        effect(spinnerBottom)
        next((0.15*period).toInt())
        effect(spinnerTop)


        for (i in 1..reps/2) {
            effect(fadeIn)
            next(period)
            effect(fadeOut)
            next(period)
        }
    }
}
