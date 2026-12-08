import sys
import os
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))
import math

import generatepgm

generator = generatepgm.PGMGenerator()


def spin_color(color, width, start_angle, speed, rotations, center = (0, 1)):
    angle = start_angle
    while abs(angle) < rotations:
        wedge_start = angle % (2 * math.pi)
        wedge_end = (angle + width) % (2 * math.pi)
        for bulb in generator.bulbs.values():
            x, y = bulb["position"]
            theta = math.atan2(y - center[1], x - center[0]) % (2 * math.pi)
            # Handle wedge that does not cross 2π boundary
            if wedge_start < wedge_end:
                in_wedge = wedge_start <= theta < wedge_end
            else:
                # Wedge crosses 2π boundary
                in_wedge = theta >= wedge_start or theta < wedge_end
            if in_wedge:
                generator.set_bulb(bulb["id"], color)
            
        generator.draw_frame()
        angle -= speed


spin_color([255, 0, 0], math.pi / 6, 0, math.pi / 10, 5 * 2 * math.pi)




generator.generate_pgm("websim/signs/uka23/pgms", "spinner")