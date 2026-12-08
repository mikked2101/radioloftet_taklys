from PIL import Image
import sys
import os
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

import generatepgm

generator = generatepgm.PGMGenerator()

def draw_frame_from_image(generator, image_file, amount=1):
    img_path = "python_generator/images/" + image_file
    
    x_low = 10
    x_high = -10
    y_low = 10
    y_high = -10
    for bulb in generator.bulbs.values():
        position = bulb["position"]
        x_low = min(x_low, position[0])
        x_high = max(x_high, position[0])
        y_low = min(y_low, position[1])
        y_high = max(y_high, position[1])

    with Image.open(img_path) as img:
        img = img.convert("RGB").resize((int((x_high - x_low + 1)*100), int((y_high - y_low + 1)*100)), Image.Resampling.LANCZOS)
        # img.show()

        for bulb in generator.bulbs.values():
            position = bulb["position"]
            pixel = img.getpixel((int((position[0] - x_low)*100), int((position[1] - y_low)*100)))
            generator.set_bulb(bulb["id"], pixel)
    
    generator.draw_frame(amount)
    return 0

if __name__ == "__main__":  
    draw_frame_from_image(generator, "Norway.png", amount=100)
    generator.generate_pgm("python_generator/scripts/uka25/pgms", "image_test")