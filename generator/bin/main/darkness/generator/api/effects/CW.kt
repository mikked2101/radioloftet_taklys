package darkness.generator.api.effects

import darkness.generator.api.BulbSet

import java.awt.*
import java.util.ArrayList
import java.util.HashMap
import java.util.Locale

class CW @JvmOverloads constructor(
    private val bulbSet: BulbSet,
    str: String,
    private val color: Color = Color.LIGHT_GRAY,
    private val framesPerDit: Int = 3,
) : EffectBase() {
    private val str = str.lowercase(Locale.getDefault())

    var totalFrames: Int = 0
        private set
    private val sequence: List<List<String>>

    init {
        val words = str.split(" ".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray()
        // Build an array of arrays (word) of arrays(letter in morse) of bools (dits and dahs)
        sequence = words.map { word -> word.toCharArray().map { c -> morseCode.getValue(c) } }

        // Really crude computation, could be more effective, but since this runs offline, meh...
        for (word in sequence) {
            for (c in word) {
                for (ditdah in c) {
                    // One for dit, 3 for dah, + one for separation
                    totalFrames += (if (ditdah == '.') framesPerDit else 3 * framesPerDit) + framesPerDit
                }

                // Add another 2 for character separation
                totalFrames += 2 * framesPerDit
            }

            // Add another 4 for word separation
            totalFrames += 4 * framesPerDit

        }
    }

    override suspend fun run() {
        // Pump out morse
        //
        // Dit = one period
        // Dah = threee periods
        // Space equal to one dit between dits and dahs
        // Space equal to one dah between characters
        // Space equal to seven dits between words

        val oldColor = bulbSet.color

        for (word in sequence) {
            for (character in word) {
                if (isCancelled)
                    return

                for (ditOrDah in character) {
                    set(bulbSet, color)
                    skip(if (ditOrDah == '.') framesPerDit else 3 * framesPerDit) // Skip 3 x dit for a dah
                    set(bulbSet, oldColor)
                    skip(framesPerDit)
                }

                // Skip two more dits between characters
                skip(2 * framesPerDit)
            }

            // Skip 4 more dits to total 7 between words
            skip(4 * framesPerDit)
        }

    }

    override fun toString() = "Effect CW on $bulbSet for color $color over $totalFrames frames."

    companion object {
        /** Map of CW codes for characters. */
        private val morseCode = HashMap<Char, String>()

        init {
            morseCode['a'] = ".-"
            morseCode['b'] = "-..."
            morseCode['c'] = "-.-."
            morseCode['d'] = "-.."
            morseCode['e'] = "."
            morseCode['f'] = "..-."
            morseCode['g'] = "--."
            morseCode['h'] = "...."
            morseCode['i'] = ".."
            morseCode['j'] = ".---"
            morseCode['k'] = "-.-"
            morseCode['l'] = ".-.."
            morseCode['m'] = "--"
            morseCode['n'] = "-."
            morseCode['o'] = "---"
            morseCode['p'] = ".--."
            morseCode['q'] = "--.-"
            morseCode['r'] = ".-."
            morseCode['s'] = "..."
            morseCode['t'] = "-"
            morseCode['u'] = "..-"
            morseCode['v'] = "...-"
            morseCode['w'] = ".--"
            morseCode['x'] = "-..-"
            morseCode['y'] = "-.--"
            morseCode['z'] = "--.."
            morseCode['æ'] = ".-.-"
            morseCode['ø'] = "---."
            morseCode['å'] = ".--.-"

            morseCode['0'] = "-----"
            morseCode['1'] = ".----"
            morseCode['2'] = "..---"
            morseCode['3'] = "...--"
            morseCode['4'] = "....-"
            morseCode['5'] = "....."
            morseCode['6'] = "-...."
            morseCode['7'] = "--..."
            morseCode['8'] = "---.."
            morseCode['9'] = "----."

            morseCode['.'] = ".-.-.-"
            morseCode[','] = "--..--"
            morseCode['?'] = "..--.."
            morseCode['\''] = ".----."
            morseCode['!'] = "-.-.--"
            morseCode['/'] = "-..-."
            morseCode['('] = "-.--."
            morseCode[')'] = "-.--.-"
            morseCode['&'] = ".-..."
            morseCode[':'] = "---..."
            morseCode[';'] = "-.-.-."
            morseCode['='] = "-...-"
            morseCode['+'] = ".-.-."
            morseCode['-'] = "-....-"
            morseCode['-'] = "..--.-"
            morseCode['"'] = ".-..-."
            morseCode['$'] = "...-..-"
            morseCode['@'] = ".--.-."
        }
    }
}
