package darkness.generator.scripts.uka23

import darkness.generator.api.BulbGroup
import darkness.generator.api.effects.Spinner
import darkness.generator.api.effects.Hold


import java.awt.Color

/**
 * A sequence visualizing waves passing over a number of gradient-stripes.
*/
class DoubleSpinner: BaseScript() {
    private val leftArmColor = Color(239, 71, 111)
    private val rightArmColor = Color(6, 214, 160)
    private val backgroundColor = Color(7, 59, 76)

    private val width = 0.7f
    private val nRotations = 12f
    private val period = 12*80
    private val nArms = 2

    // allBulbs = letters.flatMap { letter -> letter.allBulbs }

    val centerX = bulb(30).x
    val centerY = bulb(58).y
    val center = floatArrayOf(centerX, centerY, 0.0f)


    override suspend fun run() {
        super.run()

        val leftBulbs = BulbGroup(listOf(A, C, E, G).flatMap { letter -> letter.allBulbs })
        val rightBulbs = BulbGroup(listOf(B, D, F).flatMap { letter -> letter.allBulbs })


        set(allBulbsGroup, Color(0,0,0))
        next(20)

        val leftSpin = Spinner(
                    bulbSet = leftBulbs,
                    centerPoint = center,
                    fromColor = backgroundColor,
                    armColor = leftArmColor,
                    width = width,
                    nRotations = nRotations,
                    period = period,
                    nArms = nArms
        )
        val rightSpin = Spinner(
                    bulbSet = rightBulbs,
                    centerPoint = center,
                    fromColor = backgroundColor,
                    armColor = rightArmColor,
                    width = width,
                    nRotations = nRotations,
                    period = period,
                    nArms = nArms
        )
        val outSpin = Spinner(
                    bulbSet = allBulbsGroup,
                    centerPoint = center,
                    fromColor = backgroundColor,
                    armColor = Color(0, 0, 0),
                    toColor = Color(0, 0, 0),
                    width = 2f,
                    nRotations = 1f,
                    period = 60,
                    nArms = 1
        )
        outSpin.priority = 5

        effect(leftSpin)
        effect(rightSpin)
        next(period-20)

        effect(outSpin)
        next(60)

        set(allBulbsGroup, Color(0,0,0))



        // Spin out
        // val spinOut = Spinner(allBulbsGroup, center, red, Color(0,0,0), Color(0,0,0), 1f, 1f, 40, 2)
        // spinOut.priority = 35
        // effect(spinOut)
        // next(40)



    }
}
