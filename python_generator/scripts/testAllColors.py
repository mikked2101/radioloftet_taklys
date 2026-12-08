import sys
import os
import random
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

import generatepgm

generator = generatepgm.PGMGenerator()

brightness = 0
step = 3

off = [0, 0, 0]
red = [255, 0, 0]
green = [0, 255, 0]
blue = [0, 0, 255]

def test_all_colors(generator):
    # Test all colors by setting each bulb to red, green, blue, and off
    generator.set_all_bulbs(red)
    generator.draw_frame(3)
    generator.set_all_bulbs(green)
    generator.draw_frame(3)
    generator.set_all_bulbs(blue)
    generator.draw_frame(3)
    generator.set_all_bulbs(off)
    generator.draw_frame(3)


if __name__ == "__main__":
    test_all_colors(generator)
    generator.generate_pgm(path="box_testing/", filename="all_colors")