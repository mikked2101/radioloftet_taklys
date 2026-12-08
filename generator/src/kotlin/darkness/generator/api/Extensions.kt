package darkness.generator.api

import java.awt.Color
import kotlin.math.roundToInt

fun Color.withAlpha(alpha: Float) : Color {
    return Color(red, green, blue, (alpha*255).roundToInt())
}

val Color.alphaFloat : Float get() = alpha.toFloat() / 255f
