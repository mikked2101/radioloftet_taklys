package darkness.generator.scripts.uka25

import darkness.generator.api.BulbRGB
import java.awt.Color

class Shoot : BaseScript() {
    override suspend fun run() {
        super.run()

        val pathForLetter = mapOf(
            0 to group(137 downTo 122),
            1 to group(137 downTo 120),
            2 to group(137 downTo 118),
            3 to group(137 downTo 116),
            4 to group(137 downTo 115),
            5 to group(101 .. 113),
            6 to group(101 .. 111),
            7 to group(101..110)
        )

        var previousBulb: BulbRGB? = null
        for ((i, letter) in actualLetters.withIndex()) {
            rgbFade(stjert, gold, 10)
            next(15)
            rgbFade(stjert, Color.BLACK, 3)
            previousBulb = null
            for (bulb in pathForLetter.getValue(i)) {
                rgbFade(bulb, gold, 2)
                next(1)
                if (previousBulb != null) {
                    rgbFade(previousBulb, Color.BLACK, 2)
                }
                previousBulb = bulb
            }
            rgbFade(previousBulb!!, Color.BLACK, 2)
            rgbFade(letter, gold, 5)
            next(15)
            rgbFade(letter, ukeRød, 5)
            next(10)
//            val fadeFrames = 8
//            for (f in 0 .. fadeFrames + 1) { // +1 to keep the
//                val minY = letter.allBulbs.minOf { it.y }
//                val maxY = letter.allBulbs.maxOf { it.y }
//                for (bulb in letter.allBulbs) {
//                    val progress = f.toFloat() / fadeFrames
//                    val relativeY = (maxY - bulb.y) / (maxY - minY)
//                    val diff = progress - relativeY
//                    val brightness = when {
//                        diff < -0.1f -> 0f
//                        diff > 0.1f -> 1f
//                        else -> (diff + 0.1f) / 0.2f
//                    }
//                    println("Brightness for ${bulb.id} at ${bulb.y}: $brightness")
//                    val color = Color((gold.red * brightness).roundToInt(), (gold.green * brightness).roundToInt(), (gold.blue * brightness).roundToInt())
//                    set(bulb, color)
//                }
//                next()
//            }
//            next(15)
        }

        for (i in 0 until 3) {
            rgbFade(actualLettersGroup, Color.BLACK, 5)
            next(8)
            rgbFade(actualLettersGroup, ukeRød, 5)
            next(5)
        }

        rgbFade(stjert, gold, 10)
        next(15)
        rgbFade(stjert, Color.BLACK, 3)
        for (id in 137 downTo 101) {
            val bulb = bulb(id)
            rgbFade(bulb, gold, 2)
            next(1)
            if (previousBulb != null) {
                rgbFade(previousBulb, Color.BLACK, 2)
            }
            val letterIndexToTurnOff = pathForLetter.entries.firstOrNull { it.value.allBulbs.last().id == id }?.key
            if (letterIndexToTurnOff != null) {
                rgbFade(actualLetters[letterIndexToTurnOff], Color.BLACK, 2)
            }
            previousBulb = bulb
        }
        rgbFade(previousBulb!!, Color.BLACK, 2)
        next(40)
    }
}
