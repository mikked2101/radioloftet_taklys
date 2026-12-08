package darkness.generator.scripts.uka25

import darkness.generator.api.BulbGroup
import darkness.generator.api.effects.CW
import darkness.generator.api.flatten
import java.awt.Color

class CW25 : BaseScript() {
    override suspend fun run() {
        super.run()

        val framesPerDit = 2
        val lettersPlusStjert = actualLetters.map { BulbGroup(it.allBulbs + stjert) }
        val borderMinusStjertGroup = BulbGroup(J.allBulbs.filterNot { it.id == stjert.id })

        rgbFade(lettersPlusStjert.flatten(), navyBlue, 10)
        rgbFade(borderMinusStjertGroup, mossGreen, 10)
        skip(15)

        // Using character codes so as to not easily reveal the UKEnavn
        val charCodes = listOf(99, 104, 230, 114, 114, 105, 116, 121)
        val cwEffects = lettersPlusStjert.zip(charCodes).map {
            (letter, charCode) -> CW(letter, "${charCode.toChar()}", gold, framesPerDit)
        }

        for (cwEffect in cwEffects) {
            effect(cwEffect)
            skip(cwEffect.totalFrames + framesPerDit * 1)
            cwEffect.cancel()
        }

        skip(10)
        rgbFade(lettersPlusStjert.flatten(), Color.black, 10)
        rgbFade(borderMinusStjertGroup, Color.black, 10)
        skip(15)
    }
}
