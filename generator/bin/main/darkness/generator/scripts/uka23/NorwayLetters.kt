package darkness.generator.scripts.uka23

import java.awt.Color
import darkness.generator.api.effects.Blink

/**
 * A sequence visualizing waves passing over a number of gradient-stripes.
*/
class NorwayLetters: BaseScript() {
    // Found these on wikipedia (for Norwegian flag)
    private val red = Color(255, 12, 27) // modified to look good on the sign
    private val blue = Color(0, 32, 91)
    private val white = Color(255, 255, 255)
    private val redDark = Color(100, 3, 10) // modified to look good on the sign
    private val blueDark = Color(0, 10, 30)
    private val whiteDark = Color(100, 100, 100)

    private val off = Color(0, 0, 0)

    override suspend fun run() {
        super.run()

        // Intro
        var fadeDuration = 40
        var skipDuration = 10
        next(10)
        rgbFade(A, red, fadeDuration)
        next(skipDuration)

        rgbFade(B, white, fadeDuration)
        next(skipDuration)

        rgbFade(C, blue, fadeDuration)
        next(skipDuration)
        rgbFade(D, blue, fadeDuration)
        next(skipDuration)

        rgbFade(E, white, fadeDuration)
        next(skipDuration)

        rgbFade(F, red, fadeDuration)
        next(skipDuration)

        rgbFade(G, red, fadeDuration)
        next(skipDuration)

        next(30)

        // Main loop
        fadeDuration = 10
        skipDuration = 2
        for (i in 1..10) {

            rgbFade(A, redDark, fadeDuration)
            next(skipDuration)

            rgbFade(B, whiteDark, fadeDuration)
            next(skipDuration)

            rgbFade(C, blueDark, fadeDuration)
            rgbFade(A, red, fadeDuration)
            next(skipDuration)

            rgbFade(D, blueDark, fadeDuration)
            rgbFade(B, white, fadeDuration)
            next(skipDuration)


            rgbFade(E, whiteDark, fadeDuration)
            rgbFade(C, blue, fadeDuration)
            next(skipDuration)


            rgbFade(F, redDark, fadeDuration)
            rgbFade(D, blue, fadeDuration)
            next(skipDuration)

            rgbFade(G, redDark, fadeDuration)
            rgbFade(E, white, fadeDuration)

            next(skipDuration)
            rgbFade(F, red, fadeDuration)
            next(skipDuration)

            rgbFade(G, red, fadeDuration)
            next(skipDuration)

            next(60)
        }

        // Out
        for (letter in letters) {
            rgbFade(letter, off, fadeDuration)
            skip(skipDuration)
        }
        next(30)



    }
}
