import sys
import os
import random
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

import generatepgm

generator = generatepgm.PGMGenerator()

brightness = 0

for _ in range(3):
    while(brightness <= 255):
        generator.set_all_bulbs([brightness, brightness, 0])
        generator.draw_frame(1)
        brightness += 3
    while(brightness >= 0):
        generator.set_all_bulbs([brightness, brightness, 0])
        generator.draw_frame(1)
        brightness -= 3

output_dir = sys.argv[1] if len(sys.argv) > 1 else "websim/signs/uka23/pgms"
filename = sys.argv[2] if len(sys.argv) > 2 else "breathe"
generator.generate_pgm(output_dir, filename)