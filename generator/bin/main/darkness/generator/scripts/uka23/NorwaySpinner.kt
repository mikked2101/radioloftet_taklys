package darkness.generator.scripts.uka23

import darkness.generator.api.effects.Spinner
import darkness.generator.api.effects.Hold


import java.awt.Color
import kotlin.math.sin
import kotlin.math.pow
import kotlin.math.abs
import kotlin.math.PI

/**
 * A sequence visualizing waves passing over a number of gradient-stripes.
*/
class NorwaySpinner: BaseScript() {
    // Found these on wikipedia (for Norwegian flag)
    private val red = Color(255, 12, 27) // modified to look good on the sign
    private val blue = Color(0, 32, 91)
    private val white = Color(255, 255, 255)

    private val whiteWidth = 0.25f
    private val blueWidth = whiteWidth * .5f
    private val nRotations = 6f
    private val period = 6*160
    private val nArms = 3


    val centerX = (bulb(32).x + bulb(29).x) / 2
    val center = floatArrayOf(centerX, bulb(29).y, 0.0f)

    override suspend fun run() {
        super.run()

        set(allBulbsGroup, Color(0,0,0))
        next(20)

        val redSpin = Spinner(
                    bulbSet = allBulbsGroup,
                    centerPoint = center,
                    fromColor = red,
                    armColor = white,
                    toColor = red,
                    width = whiteWidth,
                    nRotations = nRotations,
                    period = period,
                    nArms = nArms
        )
        val blueSpin = Spinner(
                    bulbSet = allBulbsGroup,
                    centerPoint = center,
                    fromColor = white,
                    armColor = blue,
                    toColor = white,
                    width = blueWidth,
                    nRotations = nRotations,
                    period = period,
                    nArms = nArms
        )
        val solidRed = Hold(allBulbsGroup, red, period)


        // Spin in red background
        val spinInn = Spinner(allBulbsGroup, center, Color(0,0,0), red, red, 1f, 1f, 40, 2)
        spinInn.priority = 15
        effect(spinInn)
        next(20)

        solidRed.priority = 10
        redSpin.priority = 20
        blueSpin.priority = 30

        // Main spinner
        effect(solidRed)
        effect(redSpin)
        effect(blueSpin)
        next(period - 10)


        // Spin out
        val spinOut = Spinner(allBulbsGroup, center, red, Color(0,0,0), Color(0,0,0), 1f, 1f, 40, 2)
        spinOut.priority = 35
        effect(spinOut)
        next(40)



    }
}
