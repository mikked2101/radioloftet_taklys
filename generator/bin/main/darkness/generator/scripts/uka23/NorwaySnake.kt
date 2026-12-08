package darkness.generator.scripts.uka23

import java.awt.Color
import darkness.generator.api.effects.SnakeFade

class NorwaySnake : BaseScript() {
    // Found these on wikipedia (for Norwegian flag)
    private val red = Color(255, 12, 27) // modified to look good on the sign
    private val blue = Color(0, 32, 91)
    private val white = Color(255, 255, 255)
    private val off = Color(0, 0, 0)

    val speed = 0.8f
    val whiteThickness = 8
    val blueThickness = 16
    val nRuns = 8

    override suspend fun run() {
        super.run()


        // Initiate a red sign
        effect(SnakeFade(allBulbsGroup, red, 20, speed))
        skip(60)

        // Loop norway-snake
        for (r in 1..nRuns) {
            effect(SnakeFade(allBulbsGroup, white, whiteThickness, speed))
            skip(whiteThickness)
            effect(SnakeFade(allBulbsGroup, blue, whiteThickness, speed))
            skip(blueThickness)
            effect(SnakeFade(allBulbsGroup, white, whiteThickness, speed))
            skip(whiteThickness)
            effect(SnakeFade(allBulbsGroup, red, whiteThickness, speed))
            skip(50)
        }

        // Snake to black
        effect(SnakeFade(allBulbsGroup, off, 6, speed))
        skip(60)
    }
}
