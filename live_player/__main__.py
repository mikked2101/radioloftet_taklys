from .ovdmx import OVDMXOutput
from .functions import *

import time
import serial
import colorsys

DMX_SERIAL_PORT = '/dev/serial/by-id/usb-Omega_Verksted_USB-_DMX_0-if00'
ESP32_SERIAL_PORT = '/dev/serial/by-id/usb-Espressif_USB_JTAG_serial_debug_unit_20:6E:F1:09:7E:F0-if00'

def main():
    dmx = OVDMXOutput(DMX_SERIAL_PORT)
    ser = serial.Serial(ESP32_SERIAL_PORT, 115200, timeout=1)

    frame = bytearray(512)
    brightness = 0
    color = 0
    START_CHANNEL = 1


    while True:
        line = ser.readline().decode(errors='ignore').strip()
        if not line:
            continue

        try:
            color_str, brightness_str = line.split(',')
            color = int(color_str)
            brightness = int(brightness_str)
        except ValueError:
            # partial line, garbage after reset, wrong number of values, etc.
            continue

        r, g, b = pots_to_rgb(color, brightness)

        set_all(frame, r, g, b)
        

        dmx.push_frame(bytes(frame))


if __name__ == "__main__":
    main()
