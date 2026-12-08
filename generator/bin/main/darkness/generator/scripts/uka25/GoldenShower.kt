package darkness.generator.scripts.uka25

import darkness.generator.api.BulbGroup
import darkness.generator.api.BulbRGB
import darkness.generator.api.effects.FanScroll
import darkness.generator.api.effects.Hold
import darkness.generator.api.effects.RGBFade
import darkness.generator.api.effects.SnakeFade
import darkness.generator.api.effects.Regn


import java.awt.Color


class GoldenShower: BaseScript() {


    suspend fun playRain(color: Color, background: Color, count: Int = 1) {
        repeat(count) {
            val regntest = Regn(
                allBulbsGroup,
                color,
                background
            )
            regntest.priority = 100
            effect(regntest)
        }
    }

    override suspend fun run() {
        super.run() // Initialiserer allBulbsGroup og andre variabler
        // Hvis du ønsker å bruke bakgrunnseffekt, gjør det her etter super.run():
        val hold = Hold(allBulbsGroup, Color(92, 83, 24), 1)

        hold.priority = 10
        effect(hold)
        val rainColor = Color(0xF2, 0x9F, 0x05)
        playRain(color = rainColor, background = Color(92, 83, 24), count = 10)


    }
}
