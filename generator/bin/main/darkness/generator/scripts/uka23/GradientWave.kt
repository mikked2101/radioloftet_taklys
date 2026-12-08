package darkness.generator.scripts.uka23

import java.awt.Color
import kotlin.math.sin
import kotlin.math.pow
import kotlin.math.abs
import kotlin.math.PI

/**
 * A sequence visualizing waves passing over a number of gradient-stripes.
*/
class GradientWave : BaseScript() {
    // Found these on wikipedia (for Norwegian flag)
    private val red = Color(186, 12, 47)
    private val blue = Color(0, 32, 91)
    private val white = Color(255, 255, 255)

    // Colors: list of colors to be displayed from bottom to top
    // mixDegree: how "fast" the gradient mixes colors (1 = linear, 2 = square, ...)
    //            illustration of mixDegrees from low to high:  __..--  __.--  __--
    // squeezeFactor: larger number squeezes the colors closer together
    private val colors: List<Color> = listOf(red, white, blue, blue, white, red)
    private val mixDegree: Int = 2
    private val squeezeFactor = 1.7f

    // Speed: number of waves passed per period
    // Length: how many "sign-widths" each full wave is
    // Amplitude: height of wave relative to neighboring colors (1 = up to next color)
    // Period: how many frames for a full period
    private val waveSpeed: Int = 4
    private val waveLenght: Float = 1.8f
    private val waveAmplitude: Float = 2.2f
    private val wavePeriod: Int = 180


    override suspend fun run() {
        super.run()

        // TODO: implement in a nicer way
        val time = Array(wavePeriod) { it * 1f/wavePeriod }
        val replays = 10
        for (r in 0 until replays) {
            for (t in time) {
                for (bulb in allBulbs) {
                    set(bulb, colorMap(bulb.position, t))
                }
                next()
            }
        }
    }

    private fun gradientColor(relativeHeight: Float): Color {
        /**
          * Given a relative height, return the appropriate gradient color
          * This is done by calculating the line-
          * segment between two color-vectors:
          *     Let A, B be the two colors, and s in [0,1].
          *     Then the gradient color is A*s + B(1-s)
        */

        // Boundry conditions (extend border colour)
        if (relativeHeight <= 0f) {
            return colors.first()
        } else if (relativeHeight >= colors.size - 1) {
            return colors.last()
        }

        fun pathMap(s: Float, n: Int) : Float {
            // Definve rate of change in colour for gradient. Higher n is faster change
            assert(0f <= s && s <= 1f)
            if (s<0.5) {
                return 0.5f*(2*s).pow(n)
            } else {
                return 1f-0.5f*abs(2*(s-1)).pow(n)
            }
        }


        // Find which gradient-intervall we are working on
        var gradientIdx = relativeHeight.toInt()
        val startColor = colors[gradientIdx]
        val endColor = colors[gradientIdx+1]


        // s is the normalized distance inside the gradient intervall
        val s = pathMap(relativeHeight - gradientIdx, mixDegree)

        val r: Int = (startColor.red*(1-s) + endColor.red*s).toInt()
        val g: Int = (startColor.green*(1-s) + endColor.green*s).toInt()
        val b: Int = (startColor.blue*(1-s) + endColor.blue*s).toInt()

        return Color(r, g, b)
    }

    private fun colorMap(pos: FloatArray, t: Float = 0f ) : Color {
        /**
          * Given an [x, y] coordinate and a time, calculate the color.
          * @param pos A list of two floats depicting x and y coordinates
          * @param t Float describing time in the intervall [0,1]
        */

        // Not optimal to calulate height and width every call
        val maxY  = allBulbs.maxOf{it.y} // Offset for the "!"
        val minY = allBulbs.minOf{it.y}
        val height = maxY - minY // 3.2694

        val maxX  = allBulbs.maxOf{it.x}
        val minX = allBulbs.minOf{it.x}
        val width = maxX - minX // 10.008599

        val relativeX = pos[0] / width
        val relativeY = squeezeFactor * (pos[1] - minY) * (colors.size - 1)/height

        return gradientColor((relativeY + waveAmplitude * (sin((waveSpeed * t + relativeX/waveLenght)*2*PI.toFloat()))))
    }
}

