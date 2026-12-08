import sys
import os
import random
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

import generatepgm

generator = generatepgm.PGMGenerator()

def sparkle(generator, times):
    for _ in range(times):  
        for bulb in generator.bulbs:
            r = random.randint(1, 100)
            if r < 30:
                generator.set_bulb(bulb, [255, 255, 255])
            else:
                generator.set_bulb(bulb, [0, 0, 0])
        generator.draw_frame(1)

    for i in range(255):
        for bulb in generator.bulbs:
            r = random.randint(1, 100)
            if r < 30:
                generator.set_bulb(bulb, [255-i, 255-i, 255-i])
            else:
                generator.set_bulb(bulb, [0, 0, 0])
        generator.draw_frame(1)

if __name__ == "__main__":
    
    sparkle(generator, 0)
    generator.generate_pgm("box_testing", "sparkle")