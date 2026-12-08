package darkness.generator.scripts.uka25
import darkness.generator.api.effects.Blink
import darkness.generator.api.effects.Aurora
import darkness.generator.api.BulbRGB
import darkness.generator.api.BulbSet
import java.awt.Color

class RandiTest : BaseScript() {
    override suspend fun run() {
        super.run()
        // set(F, 255, 0, 0)
        // skip(10)
        val off = Color(0,0,0)
        // val blink1 = Blink(I, 20, gold_color)
        // blink1.priority = 20
        // effect(blink1)
        // skip(50)

        for (i in 0 until 10) {
            val blink1 = Blink(I, 2, gold)
            blink1.priority = 20
            effect(blink1)
            skip(3)
            }

        for (i in 0 until letters.size - 1) {
            val letter = letters[i]
            rgbFade(letter, hotPink, 6)
            skip(3)
        }
        skip(4)

        for (i in 0 until letters.size - 1) {
            val letter = letters[i]
            rgbFade(letter, off, 6)
            skip(3)
        }
        skip(4)

        //101
        for ((i, j) in (44..62).zip(80 downTo 62)) {
            val bulb1 = allBulbs[i]
            val bulb2 = allBulbs[j]

            rgbFade(bulb1, gold, 6)
            rgbFade(bulb2, gold, 6)

            skip(1)
        }
        skip(10)

        for ((i, j) in (21..40).zip(20 downTo 0)) {
            val bulb1 = allBulbs[i]
            val bulb2 = allBulbs[j]

            rgbFade(bulb1, gold, 6)
            rgbFade(bulb2, gold, 6)

            skip(1)
        }
        skip(10)
        

        //137

   
    }
}
