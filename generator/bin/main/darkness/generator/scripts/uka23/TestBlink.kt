package darkness.generator.scripts.uka23

import darkness.generator.api.effects.Blink

class TestBlink : BaseScript() {
    override suspend fun run() {
        super.run()

        for ((i, letter) in letters.withIndex()) {
            set(letter, 127 + (i * 128 / 7), 0, 0)
        }
        skip(20)

        for (j in 0 until 10) {
            for ((i, letter) in letters.withIndex()) {
                val blink = Blink(letter, 2 + i)
                blink.priority = 42
                effect(blink)
            }
            skip(10)
        }
    }
}
