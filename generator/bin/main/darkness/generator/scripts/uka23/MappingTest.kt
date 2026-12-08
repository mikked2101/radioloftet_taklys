package darkness.generator.scripts.uka23

import java.awt.Color

class MappingTest : BaseScript() {
    override suspend fun run() {
        super.run()

        val maxBulbs = letters.maxOf { it.numBulbs }
        for (i in 0 until maxBulbs) {
            for (letter in letters) {
                if (i < letter.numBulbs) {
                    set(letter.getBulb(i), Color.WHITE)
                }
            }
            skip(20)
            for (letter in letters) {
                if (i < letter.numBulbs) {
                    set(letter.getBulb(i), Color.BLACK)
                }
            }
        }
    }
}
