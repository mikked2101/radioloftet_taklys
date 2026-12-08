package darkness.generator.scripts.uka21

import java.awt.Color
import darkness.generator.api.BulbGroup


class Corruption : BaseScript() {
    override suspend fun run() {
        super.run()

        val color = Color(128, 0, 128)

        val razz = BulbGroup(A.allBulbs.plus(B.allBulbs).plus(C.allBulbs).plus(D.allBulbs))
        val atazz = BulbGroup(F.allBulbs.plus(G.allBulbs).plus(H.allBulbs).plus(I.allBulbs).plus(J.allBulbs))


        val razzEnd = razz.allBulbs.maxOf { it.x }
        val razzStart = razz.allBulbs.minOf { it.x }

        val atazzEnd = atazz.allBulbs.maxOf { it.x }
        val atazzStart = atazz.allBulbs.minOf { it.x }


        val step = (razzEnd - razzStart) / (3 * 20)
        val atazzStep = (atazzEnd - atazzStart) / (3 * 20)

        var x = razzStart
        var atazzX = atazzEnd


        while (x <= razzEnd) {
            for (bulb in razz.allBulbs) {
                val bulbx = bulb.x
                if (bulbx <= x) {
                    set(bulb, color)
                } else {
                    set(bulb, 0, 0, 0)
                }
            }
            for (bulb in atazz.allBulbs) {
                val bulbx = bulb.x
                if (bulbx >= x) {
                    set(bulb, color)
                } else {
                    set(bulb, 0, 0, 0)
                }
            }
            skip(1)
            x += step
            atazzX -= atazzStep
        }


        skip(5 * 20)
    }
}
