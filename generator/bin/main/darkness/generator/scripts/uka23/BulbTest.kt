package darkness.generator.scripts.uka23

class BulbTest : BaseScript() {
    override suspend fun run() {
        super.run()

        for(bulb in allBulbs) {
            set(bulb, 255, 0, 0)
            skip(10)
            set(bulb, 0, 255, 0)
            skip(10)
            set(bulb, 0, 0, 255)
            skip(10)
            set(bulb, 255, 255, 255)
            skip(10)
            set(bulb, 0, 0, 0)
        }
    }
}
