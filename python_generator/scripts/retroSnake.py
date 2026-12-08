import sys
import os
import random
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

import generatepgm
from sparkle import sparkle

generator = generatepgm.PGMGenerator()

border_bulbs = []
other_bulbs = []
snake_bulbs_id = []
slowness = 3

for bulb in generator.bulbs:
    if bulb >  100 or bulb == 80:
        border_bulbs.append(bulb)
    else:
        other_bulbs.append(bulb)

snake_pos = 3
apple_pos = len(border_bulbs) - 1

border_full = False
snake_length = 3
growing = False

for bulb in generator.bulbs:
    generator.set_bulb(bulb, [0, 0, 0])

generator.fade_in(other_bulbs, [255, 255, 255], 50)
generator.fade_in(80, [255, 0, 0], 50)
generator.draw_frame(40)

generator.set_bulb(100, [0, 255, 0])
generator.draw_frame(slowness)
generator.set_bulb(101, [0, 255, 0])
generator.draw_frame(slowness)
generator.set_bulb(102, [0, 255, 0])
generator.draw_frame(slowness)

while snake_length < len(border_bulbs) - 1:

    for bulb in border_bulbs:
        generator.set_bulb(bulb, [0, 0, 0])

    if growing == True:
        snake_length += 1
        growing = False

    if snake_pos == apple_pos:
        snake_length += 1
        growing = True

        


    for i in range(snake_length):
        if snake_pos - i < 0:
            snake_bulbs_id.append(len(border_bulbs) + (snake_pos - i))
        else:
            snake_bulbs_id.append(snake_pos - i)
    
    if snake_pos == apple_pos:
        while snake_length < len(border_bulbs) - 1:
            apple_pos = random.randint(0, len(border_bulbs) - 1)
            if apple_pos not in snake_bulbs_id:
                break

    

    for i in range(len(snake_bulbs_id)):
        generator.set_bulb(border_bulbs[snake_bulbs_id[i]], [0, 255, 0])

    generator.set_bulb(border_bulbs[apple_pos], [255, 0, 0])


    generator.draw_frame(slowness)
    snake_pos += 1
    if snake_pos >= len(border_bulbs):
        snake_pos = 0
    
    snake_bulbs_id = []

sparkle(generator, 0)

generator.generate_pgm("generator/output", "retroSnake")