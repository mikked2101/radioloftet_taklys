import sys
import os
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

import generatepgm

generator = generatepgm.PGMGenerator()

for bulb in generator.bulbs:
    generator.set_bulb(bulb, [255, 255, 255]) 
    generator.draw_frame(1)


generator.generate_pgm("box_testing", "bulbByBulb")