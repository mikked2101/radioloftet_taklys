package darkness.generator.scripts.uka23

import java.awt.Color
import darkness.generator.api.BulbGroup
import darkness.generator.api.effects.EffectBase
import darkness.generator.api.effects.Blink
import darkness.generator.api.effects.PeriodicBlink
import darkness.generator.api.effects.HSBFade
import darkness.generator.api.effects.PointRainbow
import darkness.generator.api.effects.Aurora
import darkness.generator.api.BulbRGB
import darkness.generator.api.BulbSet
import kotlin.random.Random

import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.sin




class Avduking : BaseScript() {
    val on = Color(185, 225, 225)
    val low = Color(50, 50, 50)
    val off = Color(0, 0, 0)


    // Picks out a random subset of a bulbgroup
    fun randBulbSubset(bulbGroup: BulbGroup, nBulbs: Int): BulbGroup {
            var randSubset = bulbGroup.shuffled().take(nBulbs)
            return BulbGroup(randSubset)
    }

    // Used for heartbeat
    fun dist_bulbs(bulb_1: BulbRGB, bulb_2: BulbRGB):Double{
        val x_1 = bulb_1.x.toDouble()
        val y_1 = bulb_2.y.toDouble()

        val x_2 = bulb_2.x.toDouble()
        val y_2 = bulb_2.y.toDouble()

        val dist_x = (x_2.minus(x_1))*(x_2.minus(x_1))
        val dist_y = (y_2.minus(y_1))*(y_2.minus(y_1))

        val dist = Math.sqrt(dist_x.plus(dist_y))

        return dist
    }

    // Used for horizontal rainbow

    override suspend fun run() {
        super.run()


        // Groups of 1(A, C, F)  2(B, E)  3(D, G)
        val bg_1 = group(1, 2, 3, 4, 5, 6, 7, 8, 9, 18, 19, 20, 21, 22, 23, 24, 25, 26, 48, 49, 50, 51, 52, 53, 54, 55, 56)
        val bg_2 = group(10, 11, 12, 13, 14, 15, 16, 17, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47)
        val bg_3 = group(27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 57, 58, 59, 60)
        val bg_4 = group(1, 2, 3, 4, 5, 6, 7, 8, 9, 18, 19, 20, 21, 22, 23, 24, 25, 26, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 57, 58, 59, 60)


        val listCrack4 = listOf(1,0,12,15,18,24,27,33,32,36,40,45,48,53,56,57,58,59)
        val listCrack5 = listOf(8,7,6,10,16,18,24,27,33,31,35,39,44,47,48,53,54,55)


        // Delay start by 0.5s
        set(allBulbsGroup, off )
        skip(30)


        // Initial blinking inn {{{

        effect(Blink(bg_1, 2, on))
        skip(3)
        effect(Blink(bg_1, 2, on))
        skip(3)

        skip(20)
        effect(Blink(bg_2, 2, on))
        skip(1)
        effect(Blink(bg_3, 2, on))
        skip(3)

        skip(16)
        effect(Blink(bg_4, 2, on))
        skip(1)
        effect(Blink(B, 2, on))
        effect(Blink(D, 2, on))
        skip(3)

        skip(30)
        set(allBulbsGroup, on)
        skip(40)


        for (i in 0..6) {
            effect(Blink(randBulbSubset(allBulbsGroup, 2), 2))
            skip(6)
        }
        skip(7)

        for (i in 0..6) {
            effect(Blink(randBulbSubset(allBulbsGroup, 4), 2))
            skip(4)
        }
        skip(8)

        for (i in 0..12) {
            effect(Blink(randBulbSubset(allBulbsGroup, 8), 2))
            skip(2)
        }
        skip(8)

        set(allBulbsGroup, on)
        for (i in 3..30) {
            if (i == 22) {
                rgbFade(D, uke_blå, 18)
            } else if (i == 24) {
                hold(D, uke_blå, 72)
            }
            for (j in 1..3) {
                effect(Blink(randBulbSubset(bg_1, i), 2, off))
                skip(1)

                effect(Blink(randBulbSubset(bg_2, i), 2, off))
                skip(1)

                effect(Blink(randBulbSubset(bg_3, i), 2, off))
                skip(1)
            }
        }
        skip(2)

        set(allBulbsGroup, off)
        skip(50)

        /// }}}

        // Pink passing {{{

        for (letter in letters) {
            rgbFade(letter, 220, 0, 220, 6)
            skip(3)
        }
        skip(4)

        for (letter in letters) {
            rgbFade(letter, off, 6)
            skip(3)
        }
        skip(4)
        /// }}}

        // Gradual motion GRADIENT {{{


        val listSplit = listOf(31,30,32,29,34,33,28,35,27,36,26,25,37,24,38,23,39,22,40,21,41,20,42,19,43,18,44,17,45,16,46,15,47,14,48,13,49,12,50,11,51,10,52,9,53,8,54,7,55,6,56,5,57,4,58,3,59,2,1,0)
        val listSplitReversed = listSplit.reversed()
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


        /// }}}

        // More motion SPINNER {{{

        val met_gold = Color(212, 175, 55)
        val met_red = Color(166, 44, 43)

        val center = allBulbsGroup.position
        center[1] += 0.2f // Avoid getting two center bulbs

        // var theta = -Math.PI  // Have not figured this one out
        // val omega = .2 // Omega defines the speed of the spinning arms
        // val epsilon = .26 // Sets the epsilon angle, meaning it defines how wide the "fan"arm is gonna be
        // val delta = .3f // Sets how big the center is, with .3f (In this case) it makes only buld 29 be center
        // val frames = 200 // frames value defines how long the spinn effect is gonna last

        // val onColor = Color(166, 44, 0) // Sets the color of the spinning arms
        // val offColor = Color.BLACK // Stes the color of the bulbs that are off
        // val centerColor = Color(166, 44, 43) // Sets the color of the senter bulb

        var theta = -Math.PI
        val omega = .3
        val epsilon = .26
        val delta = .2f
        var frames = 200

        val onColor = Color.BLACK
        val offColor = met_gold
        val centerColor = met_gold

        // Fades the bulbs inn
        for (bulb in allBulbs) {
            rgbFade(bulb, 212, 175, 55, 10)
        }

        skip(10)

        frames = 100
        for (i in 0 until frames) {
            for (bulb in allBulbs) {
                val x = (bulb.x - center[0]).toDouble()
                val y = (bulb.y - center[1]).toDouble()

                if (abs(atan2(y, x) - theta) < epsilon || abs(atan2(-y, -x) - theta) < epsilon) {
                    set(bulb, onColor)
                } else {
                    set(bulb, offColor)
                }

                // If darn close to the center, set anyway
                if (abs(x) < delta && abs(y) < delta) {
                    set(bulb, centerColor)
                }
            }

            theta += omega

            if (theta > Math.PI)
                theta = -Math.PI

            next()
        }

        // Fade Two

        for (i in 0 until frames) {
            for (bulb in allBulbs) {
                val x = (bulb.x - center[0]).toDouble()
                val y = (bulb.y - center[1]).toDouble()

                if (abs(atan2(y, x) - theta) < epsilon || abs(atan2(-y, -x) - theta) < epsilon) {
                    set(bulb, met_red)
                } else {
                    set(bulb, offColor)
                }

                // If darn close to the center, set anyway
                if (abs(x) < delta && abs(y) < delta) {
                    set(bulb, centerColor)
                }
            }

            theta += omega

            if (theta > Math.PI)
                theta = -Math.PI

            next()

            if (i > frames - 20) {
                effect(Blink(randBulbSubset(allBulbsGroup, 4), 2, met_red))
                skip(2)
            }
        }

        skip(6)
        set(allBulbsGroup, 0, 0, 0)
        skip(40)


        /// }}}

        // Static-ish RAINBOW {{{

        val pointRainbow = PointRainbow(allBulbs, floatArrayOf(5.0f, 0.7f), 4f)

        // Turn off the brightness, and start fading in
        pointRainbow.brightness = 0.0f
        effect(pointRainbow)

        next()
        for (frame in 1..30) {
            pointRainbow.brightness = 0.4f * frame / 30.0f
            next()
        }

        // Start moving the center point around
        for (frame in 0 until 30 * 10) {
            val y = 0.7f + 0.5f * sin(frame * 0.06).toFloat()
            val x = 5.0f + 6f * sin(frame * 0.004).toFloat()
            pointRainbow.setCenterPos(x, y)

            // Fade back to black
            var fadeDuration = 60
            if (frame > 30*10 - fadeDuration) {
                pointRainbow.brightness = pointRainbow.brightness*(1.0f - (frame - (30*10 - fadeDuration)) / fadeDuration.toFloat())
            }
            next()
        }

        pointRainbow.cancel()
        pointRainbow.brightness = 0.0f
        set(allBulbsGroup, off)
        skip(10)


        /// }}}

        // Shooting stars {{{

        for (i in 0 until listCrack4.size-1 step 2) {
            set(allBulbs[listCrack4[i]], on)
            set(allBulbs[listCrack4[i+1]], on)
            skip(1)
        }
        skip(20)

        for (j in 0..3) {
            for (i in 0 until listCrack4.size+3 step 2) {
                if (i < listCrack4.size-1) {
                    set(allBulbs[listCrack4[i]], off)
                    set(allBulbs[listCrack4[i+1]], off)
                }

                if (i > 4) {
                    set(allBulbs[listCrack4[i-6]], on)
                    set(allBulbs[listCrack4[i-5]], on)
                }
                skip(1)
            }
        }
        skip(10)

        for (i in 0 until listCrack5.size-1 step 2) {
            set(allBulbs[listCrack5[i]], on)
            set(allBulbs[listCrack5[i+1]], on)
            skip(1)
        }
        for (j in 0..3) {
            for (i in 0 until listCrack5.size+3 step 2) {
                if (i < listCrack4.size-1) {
                    set(allBulbs[listCrack5[i]], off)
                    set(allBulbs[listCrack5[i+1]], off)
                }

                if (i > 4) {
                    set(allBulbs[listCrack5[i-6]], on)
                    set(allBulbs[listCrack5[i-5]], on)
                }
                skip(1)
            }
        }
        skip(20)

        for (i in 0 until listCrack5.size-1 step 2) {
            set(allBulbs[listCrack5[i]], off)
            set(allBulbs[listCrack5[i+1]], off)
            skip(1)
        }
        for (i in 0 until listCrack4.size-1 step 2) {
            set(allBulbs[listCrack4[i]], off)
            set(allBulbs[listCrack4[i+1]], off)
            skip(1)
        }
        skip(20)
        /// }}}

        // SNAKE {{{
        var trail_length = 4
        for (i in 0 until allBulbs.size+trail_length*3) {
            var bulb_nr1 = i - trail_length*1
            var bulb_nr2 = i - trail_length*2
            var bulb_nr3 = i - trail_length*3
            if (i >= 0 && i < allBulbs.size) {
                set(allBulbs[i], uke_gull)
            }
            if (bulb_nr1 >= 0 && bulb_nr1 < allBulbs.size) {
                set(allBulbs[bulb_nr1], uke_blå)
            }
            if (bulb_nr2 >= 0 && bulb_nr2 < allBulbs.size) {
                set(allBulbs[bulb_nr2], uke_gull)
            }
            if (bulb_nr3 >= 0 && bulb_nr3 < allBulbs.size) {
                set(allBulbs[bulb_nr3], uke_blå)
            }
            skip(1)
        }
        trail_length = 8
       for (i in allBulbs.size+trail_length*3-1 downTo 0-trail_length*3-1 ) {
            val bulb_nr1 = i + trail_length*1
            val bulb_nr2 = i + trail_length*2
            val bulb_nr3 = i + trail_length*3
            if (i >= 0 && i < allBulbs.size) {
                set(allBulbs[i], uke_gull)
            }
            if (bulb_nr1 >= 0 && bulb_nr1 < allBulbs.size) {
                set(allBulbs[bulb_nr1], uke_rød)
            }
            if (bulb_nr2 >= 0 && bulb_nr2 < allBulbs.size) {
                set(allBulbs[bulb_nr2], uke_gull)
            }
            if (bulb_nr3 >= 0 && bulb_nr3 < allBulbs.size) {
                set(allBulbs[bulb_nr3], uke_lilla)
            }
            skip(1)
        }
        // }}}

        // Sliding letters {{{

        set(allBulbsGroup, uke_lilla)
        skip(60)

        for (j in 0..1) {
            for ((i, letter) in letters.withIndex()) {
                val blink = Blink(letter, 2 + i, off)
                effect(blink)
                skip(i)
            }
            skip(20)
        }

        for (letter in letters) {
            set(letter, off)
            skip(3)
        }
        skip(20)
        /// }}}

        // Green poop {{{

        val fadeInn = 6
        val fadeOut = 6
        val skipInn = 5
        val skipOut = 3
        val skipWait = 5

        rgbFade(letters[6],0, 255, 0, 15)
        skip(10)
        rgbFade(letters[5],0, 255, 0, fadeInn)
        skip(fadeInn)
        rgbFade(letters[5], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[4], 0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[4], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[3],0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[3], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[2],0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[2], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[1], 0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[1], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[0], 0, 255, 0, fadeInn)
        skip(25)

        //Run Two

        rgbFade(letters[5],0, 255, 0, fadeOut)
        skip(skipWait)
        rgbFade(letters[5], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[4], 0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[4], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[3],0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[3], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[2],0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[2], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[1], 0, 255, 0, fadeInn)
        skip(25)

        // Run Three

        rgbFade(letters[5],0, 255, 0, fadeOut)
        skip(skipWait)
        rgbFade(letters[5], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[4], 0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[4], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[3],0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[3], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[2],0, 255, 0, fadeInn)
        skip(25)

        // Run Four

        rgbFade(letters[5],0, 255, 0, fadeOut)
        skip(skipWait)
        rgbFade(letters[5], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[4], 0, 255, 0, fadeInn)
        skip(skipInn)
        rgbFade(letters[4], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[3],0, 255, 0, fadeInn)
        skip(25)

        // Run Five

        rgbFade(letters[5],0, 255, 0, fadeOut)
        skip(skipWait)
        rgbFade(letters[5], 0, 0, 0, fadeOut)
        skip(skipOut)
        rgbFade(letters[4], 0, 255, 0, fadeInn)
        skip(25)

        // Run Six

        rgbFade(letters[5],0, 255, 0, fadeInn)
        skip(25)

        //Run over, Pulse

        rgbFade(allBulbsGroup, 0, 55, 0, 25)
        skip(25)
        rgbFade(allBulbsGroup, 0, 175, 0, 25)
        skip(25)
        rgbFade(allBulbsGroup, 57, 255, 20, 25)
        skip(30)

        //}}}

        // Green aurora {{{

        val auroraColor = Color(57, 255, 20) // neon green

        effect(Aurora(allBulbsGroup, auroraColor, 15, 10, 30, 0.0f))

        skip(301)

        rgbFade(allBulbsGroup, off, 60)
        skip(40)


        //}}}

        // Heartbeat {{{

        val centerHeart = bulb(29) // Might sett center bulb of heart
        var r = 0.17
        var r_ = -0.03
        val w = 1.05
        val r_heart = 0

        frames = 125

        // Pink
        val strong = Color(229, 1, 1)
        val heartBeatColor = Color(137, 1, 1)
        val dim = Color(58, 0, 0)

        val largest_dist = dist_bulbs(bulb(56), centerHeart)+2*w

        rgbFade(D, dim ,2)
        skip(2)
        rgbFade(D, heartBeatColor ,5)
        skip(5)
        rgbFade(D, dim ,4)
        skip(4)
        rgbFade(D, heartBeatColor ,4)
        skip(4)
        rgbFade(D, strong ,4)
        skip(4)

        var first = true
        for (i in 0 until frames) {
            for (bulb in allBulbs) {
                // Calculate distance from bulb to center
                var dist = dist_bulbs(bulb, centerHeart)

                // If bulb is inside circle, turn on
                if((dist > r && dist < r.plus(w)) || (dist > r_ && dist < r_.plus(w))|| dist < r_heart){
                    rgbFade(bulb, heartBeatColor ,1)
                }
                else {
                    if(first && dist > r.plus(w)){
                        set(bulb, Color.black)
                    }
                    else
                        set(bulb, dim)
                }
            }
            r += 0.5
            r_+= 0.5
            skip(1)

            if(r > largest_dist){
                r = 0.17
                /*set(C, dim)
                skip(6)
                set(C, strong)
                skip(2)*/
                rgbFade(D, dim ,2)
                skip(2)
                rgbFade(D, heartBeatColor ,5)
                skip(5)
                rgbFade(D, dim ,4)
                skip(4)
                first = false
            }
            if (r_  > largest_dist) {
                r_ = -0.03
                /*set(C, 50, 0, 0)
                skip(6)
                set(C, dim)
                skip(2)*/
                rgbFade(D, heartBeatColor ,4)
                skip(4)
                rgbFade(D, strong ,2)
                //skip(4)
            }

        }

        skip(1)
        for (bulb in allBulbsGroup) {
            rgbFade(bulb, on, 50)
        }
        skip(80)



        // }}}

        // Ish marching ants {{{


        /*
        val maxX  = allBulbs.maxOf{it.x} // 5.001
        val minX = allBulbs.minOf{it.x} // 0.215

        for (bulb in allBulbs) {
            setHSB(bulb, (bulb.x-minX)/(maxX-minX), 1f, 1f)
        }
        */

        var blinkColor = off
        set(allBulbsGroup, on)
        for (blinkIncrements in listOf(2, 3, 5, 10)) {
            val subGroups = mutableListOf<BulbGroup>()

            for (i in 0 until blinkIncrements) {
                val subSet = allBulbsGroup.filter{it.id % blinkIncrements == i}
                subGroups.add(BulbGroup(subSet))
            }

            if (blinkIncrements > 2) {
                blinkColor = on
                set(allBulbsGroup, off)
            }

            for (i in 0..20) {
                effect(Blink(subGroups[i % blinkIncrements], 4, blinkColor))
                    skip(5)
            }
        }

        set(allBulbsGroup, off)
        skip(40)
        //}}}

        // Horizontal rainbow {{{
        val rainbow48 = intArrayOf(255, 255, 255, 255, 255, 255, 255, 255, 255, 223, 191, 159, 128, 96, 64, 32, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32, 64, 96, 128, 159, 191, 223, 255, 255, 255, 255, 255, 255, 255, 255)
        for (k in 3 until 12) {
            for (i in rainbow48.indices) {
                for (j in 0 until letters.size) {
                    set(letters[j], rainbow48[(i + j) % rainbow48.size], rainbow48[(i + j + 16) % rainbow48.size], rainbow48[(i + j + 32) % rainbow48.size])
                }

                // Falling apart
                print(rainbow48.size)
                if ((k == 8) and (i == 0)) {
                    val blink1 = Blink(bg_1, 10, off)
                    blink1.priority = 20
                    effect(blink1)
                    skip(1)

                    val randBlink = Blink(randBulbSubset(bg_2, 20), 20)
                    randBlink.priority = 21
                    effect(randBlink)

                    val blink2 = Blink(bg_3, 11, off)
                    blink2.priority = 20
                    effect(blink2)

                } else if ((k == 9) and (i == 11)) {
                    val blink1 = Blink(allBulbsGroup, 8, off)
                    blink1.priority = 20
                    effect(blink1)
                    skip(3)

                    val randBlink = Blink(randBulbSubset(bg_2, 20), 20)
                    randBlink.priority = 21
                    effect(randBlink)

                    val blink2 = Blink(bg_3, 11, off)
                    blink2.priority = 20
                    effect(blink2)

                } else if ((k == 10) and (i == 20)) {
                    for (j in 1..3) {
                        effect(Blink(randBulbSubset(bg_1, 30), 2, off))
                        skip(1)

                        effect(Blink(randBulbSubset(bg_2, 10), 2, off))
                        skip(1)

                        effect(Blink(randBulbSubset(bg_3, 20), 2, off))
                        skip(1)
                    }
                } else if ((k == 11) and (i == 0)) {
                    val blink1 = Blink(allBulbsGroup, 8, off)
                    blink1.priority = 20
                    effect(blink1)
                    skip(3)

                    val randBlink = Blink(randBulbSubset(bg_2, 20), 20)
                    randBlink.priority = 21
                    effect(randBlink)

                    val blink2 = Blink(bg_3, 11, off)
                    blink2.priority = 20
                    effect(blink2)
                }

                skip(1)
            }
        }
        set(allBulbsGroup, off)
        skip (4)
        val maxX  = allBulbs.maxOf{it.x} // 5.001
        val minX = allBulbs.minOf{it.x} // 0.215

        for (bulb in allBulbs) {
            setHSB(bulb, (bulb.x-minX)/(maxX-minX), 1f, 1f)
        }
        set(A, off)
        skip(3)
        set(B, off)
        skip(2)
        set(C, off)
        skip(5)

        set(E, off)
        skip(7)
        set(F, off)
        skip(40)

        effect(PeriodicBlink(G, 20))
        skip(40)


        /*
        for (i in 0 until listCrack5.size-1 step 2) {
            set(allBulbs[listCrack5[i]], on)
            set(allBulbs[listCrack5[i+1]], on)
            skip(1)
        }
        */

        skip(40)
        set(allBulbsGroup, off)
        skip(30)

        effect(Blink(allBulbsGroup, 5, on))
        skip(200)





        // }}}








        // TODO
        // Fiks overgang mellom DONE
        // Horizontal rainbow DONE
        // Aurora23 DONE
        // Heartbeat DONE
        // Farget marching ants NOT GOING TO BE DONE

        // Actual fin
    }
}
