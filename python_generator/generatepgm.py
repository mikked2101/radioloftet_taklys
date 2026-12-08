import json
import sys

#
# Generates a PGM file from a sequence. PGM is a simple image format, and we let each row in the image
# represent the channel values in a frame: the value of channel c in frame f is represented by the grayscale value
# of the pixel at column c-1 in row f. PGM files are text files with the following structure:
# - First line: the magic string "P2", meaning a grayscale PGM file
# - Second line: the width (number of channels) and height (number of frames) of the picture
# - Third line: the grayscale value that represents white; the pixel values will be between 0 and this value, inclusive.
# This will normally be 255, but if we use the transparency hack, transparency is represented by 256.
# - Subsequent lines: each line contains the values of the channels in a frame, from beginning to end
# Because the number of lines must be specified early on, this class stores all of the frames as they are being generated,
# and only outputs the PGM file at the very end.
#

class PGMGenerator: 
    def __init__(self):
        self.frames = []
        self.max_value = 255

        with open("presets/radioloftet/scene.json", "r") as f:
            self.scene_data = json.load(f)

        self.pgm_width = 512
        self.pgm_height = 0
        self.bulbs = self.make_bulb_dict()
        self.channels = self.make_channels()


    def get_width(self):
        total_bulbs = 0
        for group in self.scene_data.get("groups", []):
            bulbs = group.get("bulbs", [])
            total_bulbs += len(bulbs)
        return total_bulbs
    
    
    def make_channels(self):
        # Get the active channels from the scene data
        channels = {}
        for i in range(self.pgm_width):
            channels[i] = 0
        return channels
  

    def make_bulb_dict(self):
        #Creates a dict of bulbs, each a dict with its own position, RGB values, and group
        bulbs = {}
        module = 1
        for group in self.scene_data.get("groups", []):
            for bulb in group.get("bulbs", []):
                bulb_dict = {
                    "id": bulb[0], # Bulb ID
                    "position": [bulb[1], bulb[2]], # x and y position
                    "rgb": [0, 0, 0],  # Placeholder for RGB values
                    "channels": [bulb[3], bulb[4], bulb[5]],  # Assuming these are the channel values
                    "module": module
                }
                bulbs[bulb[0]] = bulb_dict
            module += 1
        return bulbs
    

    def draw_frame(self, amount = 1):
        # Add a frame to the list of frames
        
        for _ in range(amount):
            frame = ""
            for i in range(self.pgm_width):
                # Get the channel value for the current bulb
                channel_value = self.channels.get(i + 1, 0)
                # Add the channel value to the frame string
                frame += str(channel_value) + " "
            # Add the frame to the list of frames
            self.frames.append(frame.strip())


    def set_bulb(self, bulb_id, rgb):
        # Set the RGB values for a specific bulb
        bulb = self.bulbs.get(bulb_id)
        if bulb:
            # Set the RGB values for the bulb
            bulb["rgb"] = rgb
            # Update the channel values based on the RGB values
            self.channels[bulb["channels"][0]] = rgb[0]
            self.channels[bulb["channels"][1]] = rgb[1]
            self.channels[bulb["channels"][2]] = rgb[2]
    
    def set_module(self, module_id, rgb):
        # Set the RGB values for all bulbs in a specific module
        for bulb in self.bulbs.values():
            if bulb["module"] == module_id:
                self.set_bulb(bulb, rgb)


    def set_all_bulbs(self, rgb):
        # Set the RGB values for all bulbs
        for bulb in self.bulbs.values():
            self.set_bulb(bulb["id"], rgb)

    def fade_in(self, bulb_list, target_rgb, frames):
        # Fade in a bulb to a target RGB value over a number of frames
        if isinstance(bulb_list, int):  # Ensure bulb_list is iterable
                bulb_list = [bulb_list]
        current_rgb = [0, 0, 0]
        for frame in range(frames):
            current_rgb = [
                int(current_rgb[i] + (target_rgb[i] - current_rgb[i]) / (frames - frame)) for i in range(3)
            ]
            for bulb in bulb_list:  # bulb_list is a list of bulb ids
                self.set_bulb(bulb, current_rgb)
            self.draw_frame()
        

    def generate_pgm(self, path = "sequences", filename = "output"):
        # Generate the PGM file
        pgm = "P2\n"
        self.pgm_height = len(self.frames)
        pgm += f"{self.pgm_width} {self.pgm_height}\n"
        pgm += f"{self.max_value}\n"
        for frame in self.frames:
            # Convert each frame to a string and join with spaces
            pgm += frame + "\n"

        
        # Write PGM file with compatability for command line arguments (development mode)
        final_path = sys.argv[1] if len(sys.argv) > 1 else path
        final_filename = sys.argv[2] if len(sys.argv) > 2 else filename
        
        with open(f"{final_path}/{final_filename}.pgm", "w") as f:
            f.write(pgm)
            
