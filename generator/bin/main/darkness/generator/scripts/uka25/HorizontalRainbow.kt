package darkness.generator.scripts.uka25

import darkness.generator.api.BulbGroup
import darkness.generator.api.effects.Blink
import darkness.generator.api.effects.PeriodicBlink
import darkness.generator.api.flatten
import java.awt.Color

class HorizontalRainbow : BaseScript() {
    private fun randomBulbSubset(bulbGroup: BulbGroup, nBulbs: Int): BulbGroup {
        return BulbGroup(bulbGroup.shuffled().take(nBulbs))
    }

    override suspend fun run() {
        super.run()

        val on = Color(185, 225, 225)
        val off = Color.BLACK
//        val bg_1 = group(1, 2, 3, 4, 5, 6, 7, 8, 9,                                 18, 19, 20, 21, 22, 23, 24, 25, 26,                                                                                    48, 49, 50, 51, 52, 53, 54, 55, 56)
//        val bg_2 = group(                           10, 11, 12, 13, 14, 15, 16, 17,                                                                                 38, 39, 40, 41, 42, 43, 44, 45, 46, 47)
//        val bg_3 = group(                                                                                               27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37,                                                                            57, 58, 59, 60)
        val bg_1 = listOf(A, C, F).flatten()
        val bg_2 = listOf(B, E, H).flatten()
        val bg_3 = listOf(D, G).flatten()

        val rainbow48 = intArrayOf(255, 255, 255, 255, 255, 255, 255, 255, 255, 223, 191, 159, 128, 96, 64, 32, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32, 64, 96, 128, 159, 191, 223, 255, 255, 255, 255, 255, 255, 255, 255)
        for (k in 3 until 12) {
            for (i in rainbow48.indices) {
                for (j in 0 until letters.size) {
                    set(letters[j], rainbow48[(i + j) % rainbow48.size], rainbow48[(i + j + 16) % rainbow48.size], rainbow48[(i + j + 32) % rainbow48.size])
                }

                // Falling apart
                print(rainbow48.size)
                if ((k == 8) and (i == 0)) {
                    val blink1 = Blink(bg_1, 10, off)
                    blink1.priority = 20
                    effect(blink1)
                    skip(1)

                    val randBlink = Blink(randomBulbSubset(bg_2, 20), 20)
                    randBlink.priority = 21
                    effect(randBlink)

                    val blink2 = Blink(bg_3, 11, off)
                    blink2.priority = 20
                    effect(blink2)

                } else if ((k == 9) and (i == 11)) {
                    val blink1 = Blink(allBulbsGroup, 8, off)
                    blink1.priority = 20
                    effect(blink1)
                    skip(3)

                    val randBlink = Blink(randomBulbSubset(bg_2, 20), 20)
                    randBlink.priority = 21
                    effect(randBlink)

                    val blink2 = Blink(bg_3, 11, off)
                    blink2.priority = 20
                    effect(blink2)

                } else if ((k == 10) and (i == 20)) {
                    for (j in 1..3) {
                        effect(Blink(randomBulbSubset(bg_1, 30), 2, off))
                        skip(1)

                        effect(Blink(randomBulbSubset(bg_2, 10), 2, off))
                        skip(1)

                        effect(Blink(randomBulbSubset(bg_3, 20), 2, off))
                        skip(1)
                    }
                } else if ((k == 11) and (i == 0)) {
                    val blink1 = Blink(allBulbsGroup, 8, off)
                    blink1.priority = 20
                    effect(blink1)
                    skip(3)

                    val randBlink = Blink(randomBulbSubset(bg_2, 20), 20)
                    randBlink.priority = 21
                    effect(randBlink)

                    val blink2 = Blink(bg_3, 11, off)
                    blink2.priority = 20
                    effect(blink2)
                }

                skip(1)
            }
        }
        set(allBulbsGroup, off)
        skip (4)
        val maxX  = allBulbs.maxOf{it.x} // 5.001
        val minX = allBulbs.minOf{it.x} // 0.215

        for (bulb in allBulbs) {
            setHSB(bulb, (bulb.x-minX)/(maxX-minX), 1f, 1f)
        }
        set(A, off)
        skip(3)
        set(B, off)
        skip(2)
        set(C, off)
        skip(5)

        set(E, off)
        skip(7)
        set(F, off)
        skip(40)

        effect(PeriodicBlink(G, 20))
        skip(40)


        /*
        for (i in 0 until listCrack5.size-1 step 2) {
            set(allBulbs[listCrack5[i]], on)
            set(allBulbs[listCrack5[i+1]], on)
            skip(1)
        }
        */

        skip(40)
        set(allBulbsGroup, off)
        skip(30)

        effect(Blink(allBulbsGroup, 5, on))
        skip(200)
    }
}
