import sys
import os
import random
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

import generatepgm

generator = generatepgm.PGMGenerator()

brightness = 0
step = 3

red = [255, 0, 0]
green = [0, 255, 0]
blue = [0, 0, 255]

for _ in range(3):
    while(brightness <= 240):
        generator.set_all_bulbs([brightness, 0, 255])
        generator.draw_frame(1)
        brightness += step
    while(brightness >= 10):
        generator.set_all_bulbs([brightness, 0, 255])
        generator.draw_frame(1)
        brightness -= step


generator.generate_pgm(path="box_testing", filename="breathe")