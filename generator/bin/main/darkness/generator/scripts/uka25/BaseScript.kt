package darkness.generator.scripts.uka25

import darkness.generator.api.BulbGroup
import darkness.generator.api.BulbRGB
import darkness.generator.api.ScriptBase
import java.awt.Color

open class BaseScript : ScriptBase() {
    protected lateinit var A: BulbGroup
    protected lateinit var B: BulbGroup
    protected lateinit var C: BulbGroup
    protected lateinit var D: BulbGroup
    protected lateinit var E: BulbGroup
    protected lateinit var F: BulbGroup
    protected lateinit var G: BulbGroup
    protected lateinit var H: BulbGroup
    protected lateinit var I: BulbGroup
    protected lateinit var J: BulbGroup
    protected lateinit var letters: List<BulbGroup>
    protected lateinit var actualLetters: List<BulbGroup>
    protected lateinit var actualLettersGroup: BulbGroup
    protected lateinit var stjert: BulbRGB
    protected lateinit var border: BulbGroup
    protected lateinit var allBulbs: List<BulbRGB>
    protected lateinit var allBulbsGroup: BulbGroup
    protected lateinit var midnightPlum : Color
    protected lateinit var vintagePink : Color
    protected lateinit var yolk : Color
    protected lateinit var scarletEmber : Color
    protected lateinit var skyBlue : Color
    protected lateinit var mossGreen : Color
    protected lateinit var ukeRød : Color
    protected lateinit var navyBlue : Color
    protected lateinit var darkGrey : Color
    protected lateinit var offWhite : Color
    protected lateinit var oxfordBlue : Color
    protected lateinit var gold : Color
    protected lateinit var hotPink : Color
    protected lateinit var tiffanyBlue : Color

    // Some helpful points
    protected var xRight: Float = 0f
    protected var xLeft: Float = 0f
    protected var yTop: Float = 0f
    protected var yBottom: Float = 0f
    protected var xCenter: Float = 0f
    protected var yCenter: Float = 0f

    override suspend fun run() {
        A = group(1, 2, 3, 4, 5, 6)
        B = group(10, 11, 12, 13, 14, 15, 16)
        C = group(20, 21, 22, 23, 24, 25, 26, 27, 28)
        D = group(30, 31, 32, 33, 34, 35)
        E = group(40, 41, 42, 43, 44, 45)
        F = group(50, 51)
        G = group(60, 61, 62)
        H = group(70, 71, 72, 73, 74)
        I = group(80)
        J = group(101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137)

        letters = listOf(A, B, C, D, E, F, G, H, I, J)
        actualLetters = listOf(A, B, C, D, E, F, G, H)
        actualLettersGroup = BulbGroup(actualLetters.flatMap { it.allBulbs })
        stjert = I.allBulbs.single()
        border = J

        //Farger fra grafisk profil
        //Primærfarger
        midnightPlum = Color(0x53, 0x0E, 0x36)
        vintagePink = Color(0xFF, 0xA4, 0xBF)
        yolk = Color(0xFC, 0xB6, 0x3D)
        scarletEmber = Color(0xFF, 0x51, 0x49)
        skyBlue = Color(0xC0, 0xE5, 0xF5)
        mossGreen = Color(0x08, 0x6B, 0x56)

        //Nøytrale farger
        ukeRød = Color(0x9A, 0x19, 0x15)
        navyBlue = Color(0x22, 0x3A, 0x5E)
        darkGrey = Color(0x2A, 0x29, 0x29)
        offWhite = Color(0xFD, 0xF6, 0xEF)

        //Revyens fargepalett (kostyme)
        oxfordBlue = Color(0x02, 0x25, 0x4F)
        gold = Color(0xF5, 0xD0, 0x00)
        hotPink = Color(0xFF, 0x69, 0xB4)
        tiffanyBlue = Color(0x59, 0xD9, 0xD5)


        allBulbs = letters.flatMap { letter -> letter.allBulbs }
        allBulbsGroup = BulbGroup(allBulbs)

        xRight  = allBulbs.maxOf { it.x }
        xLeft   = allBulbs.minOf { it.x }
        yTop    = allBulbs.maxOf { it.y }
        yBottom = allBulbs.minOf { it.y }
        xCenter = (xRight + xLeft) / 2
        yCenter = (yTop + yBottom) / 2
    }
}
