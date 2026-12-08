package darkness.generator.api.effects

import darkness.generator.api.BulbSet

import java.awt.Color
import kotlin.math.sin
import kotlin.math.cos
import kotlin.math.atan
import kotlin.math.pow
import kotlin.math.abs
import kotlin.math.PI

class Spinner(
    private val bulbSet: BulbSet,
    private val centerPoint: FloatArray,
    private val fromColor: Color,
    private val armColor: Color,
    private val toColor: Color = fromColor,
    private val width: Float = 0.5f,
    private val nRotations: Float = 3f,
    private val period: Int = 4*90,
    private val nArms: Int = 4
) : EffectBase() {
    override suspend fun run() {

        val time = Array(period) { it * 1f/period }
        println(time)
        var centerOffsetDistance = 0f

        // for (t in Array(period){0f}) {
        for (t in time) {
            for (bulb in bulbSet) {

                for (arm in 0 until nArms) {
                    // ALL angles are defined on [0, 2) for simplicity

                    val armAngle: Float
                    val upperAngle: Float
                    val lowerAngle: Float

                    val armStartAngle = 2*arm.toFloat()/nArms
                    val omega = 2*nRotations*t

                    when {
                        // Arms appear
                        omega < width/2 -> {
                            armAngle =  armStartAngle + width/2
                            lowerAngle = armStartAngle + width/2
                            upperAngle = (omega + armStartAngle + width/2)
                        }
                        omega <= width -> {
                            armAngle = (omega + armStartAngle) % 2
                            lowerAngle = armStartAngle + width/2
                            upperAngle = armAngle + width/2
                        }

                        // Arm disappear
                        omega > 2*nRotations - width/2 -> {
                            lowerAngle = (omega + armStartAngle) % 2 - width/2
                            upperAngle = (2*nRotations - width + armStartAngle) % 2 + width/2
                            armAngle = upperAngle
                            println("$lowerAngle   $armAngle   $upperAngle")
                            // set(bulbSet, 0, 0, 255)
                            // continue
                        }
                        omega >= 2*nRotations - width -> {
                            armAngle = (omega + armStartAngle) % 2
                            lowerAngle = armAngle - width/2
                            upperAngle = (2*nRotations - width + armStartAngle) % 2 + width/2
                            // set(bulbSet, 0, 255, 0)
                            // continue
                        }

                        // Normal spinner
                        else -> {
                            armAngle = (omega + armStartAngle) % 2
                            lowerAngle = armAngle - width/2
                            upperAngle = armAngle + width/2
                        }
                    }

                    // Offset centerpoint along the arm-axis, to include more bulbs
                    // located close to the center.
                    // TODO: find a way s.t. arms do not compete over the bulbs in the real center
                    val offsetX = -centerOffsetDistance * cos(armAngle*PI).toFloat() + centerPoint[0]
                    val offsetY = -centerOffsetDistance * sin(armAngle*PI).toFloat() + centerPoint[1]
                    val offsetCenter = floatArrayOf(offsetX, offsetY, centerPoint[2])

                    val theta = posToAngle(bulb.position, offsetCenter)

                    when {
                        theta > armAngle && theta < upperAngle -> {
                            val l = abs(armAngle - theta) / (upperAngle - armAngle)
                            set(bulb, gradientColor(armColor, fromColor, l, 3f))
                        }
                        theta + 2 > armAngle && theta + 2 < upperAngle  -> {
                            val l = abs(armAngle - (theta + 2)) / (upperAngle - armAngle)
                            set(bulb, gradientColor(armColor, fromColor, l, 3f))
                        }

                        theta < armAngle && theta > lowerAngle -> {
                            val l = (armAngle - theta) / (armAngle - lowerAngle)
                            set(bulb, gradientColor(armColor, toColor, l, 2f))
                        }
                        theta - 2 < armAngle && theta - 2 > lowerAngle -> {
                            // println("arm: $armAngle    upper: $upperAngle   lower: $lowerAngle  theta: $theta")

                            val l = abs(armAngle - (theta - 2)) / abs(armAngle - lowerAngle)
                            set(bulb, gradientColor(armColor, toColor, l, 2f))
                        }
                    }
                }
            }
            next()
        }
    }

    // override fun toString() = "Effect Spinner on $bulbSet with color $color, width $width radians, and spinnes $speed times per $period"

    private fun posToAngle(pos: FloatArray, center: FloatArray) : Float {
        /** Returnes an angle in [0,2)
        */

        val x = pos[0] - center[0]
        val y = pos[1] - center[1]
        val fPI = PI.toFloat()


        return when {
            x == 0f && y > 0f -> 0.5f
            x == 0f && y < 0f -> 1.5f

            x > 0 && y >= 0 -> atan(y/x)/fPI
            x > 0 && y < 0 -> atan(y/x)/fPI + 2
            x < 0 -> atan(y/x)/fPI + 1

            else -> 0f
        }
    }
    private fun gradientColor(
            fromColor: Color,
            toColor: Color,
            distance: Float,
            mixDegree: Float
        ): Color {
        /**
          * Given a relative height, return the appropriate gradient color
          * This is done by calculating the line-
          * segment between two color-vectors:
          *     Let A, B be the two colors, and s in [0,1].
          *     Then the gradient color is A*s + B(1-s)
          * distance is in [0, 1]
        */
        fun pathMap(s: Float, degree: Float) : Float {
            // Definve rate of change in colour for gradient. Higher n is faster change
            assert(0f <= s && s <= 1f)
            return s.pow(degree)
        }

        // s is the normalized distance inside the gradient intervall
        val s = pathMap(distance, mixDegree)

        val r: Int = (fromColor.red*(1-s) + toColor.red*s).toInt()
        val g: Int = (fromColor.green*(1-s) + toColor.green*s).toInt()
        val b: Int = (fromColor.blue*(1-s) + toColor.blue*s).toInt()
        val a: Int = (fromColor.alpha*(1-s) + toColor.alpha*s).toInt()

        return Color(r, g, b, a)
    }
}
