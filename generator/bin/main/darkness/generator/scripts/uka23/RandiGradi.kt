package darkness.generator.scripts.uka23


class RandiGradi : BaseScript() {
    val listSplit = listOf(31,30,32,29,34,33,28,35,27,36,26,25,37,24,38,23,39,22,40,21,41,20,42,19,43,18,44,17,45,16,46,15,47,14,48,13,49,12,50,11,51,10,52,9,53,8,54,7,55,6,56,5,57,4,58,3,59,2,1,0)
    val listSplitReversed = listSplit.reversed()

    override suspend fun run() {
        super.run()

            //FADING AV FARGER FREM OG TILBAKE

        for((i, bulb) in listSplit.withIndex()){
            rgbFade(allBulbs[bulb], 255,150-2*i,0+3*i,10)
            skip(1)
        }
        skip(20)

        for((i, bulb) in listSplitReversed.withIndex()){
            rgbFade(allBulbs[bulb], 0+3*i,150-2*i,255-3*i,10)
            skip(1)
        }
        skip(20)

        for((i, bulb) in listSplit.withIndex()){
            rgbFade(allBulbs[bulb], 100+2*i,255-3*i,255-2*i,10)
            skip(1)
        }
        skip(20)

        for((i, bulb) in listSplitReversed.withIndex()){
            rgbFade(allBulbs[bulb], 0+4*i,150-i, 255-3*i,10)
            skip(1)
        }
        skip(100)

        for(bulb in allBulbs) {
                rgbFade(bulb, uke_gull, 40)
            }
            skip(100)
    }
}
