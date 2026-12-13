import colorsys

def set_rgb(frame, address, r, g, b):
        """address is the fixture's 1-based DMX start address"""
        i = address - 1
        frame[i:i + 3] = bytes((r, g, b))

def set_all(frame, r, g, b):
    """Set all fixtures to the same RGB value"""
    for i in range(1, 500, 3):
        frame[i:i + 3] = bytes((r, g, b))

def pots_to_rgb(color_raw, brightness_raw):
    hue = color_raw / 4095          # 0.0 - 1.0 around the color wheel
    value = brightness_raw / 4095   # 0.0 - 1.0 brightness
    r, g, b = colorsys.hsv_to_rgb(hue, 1.0, value)
    return int(r * 255), int(g * 255), int(b * 255)