from .ovdmx import OVDMXOutput
from .functions import *

import time
import serial
import colorsys

DMX_SERIAL_PORT = '/dev/serial/by-id/usb-Omega_Verksted_USB-_DMX_0-if00'
ESP32_SERIAL_PORT = '/dev/serial/by-id/usb-Silicon_Labs_CP2102_USB_to_UART_Bridge_Controller_0001-if00-port0'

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
