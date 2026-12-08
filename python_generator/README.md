# Python generator
Hello, this is the Python generator, created so that you can make your own sequences in Python! This generator works alongside the kotlin generator in websim development mode.

## Step 1: Do the steps in the main README.
## Step 2: Write your python sequence:

In this simple example all the bulbs are set one by one:

```
import sys
import os
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))
import generatepgm
generator = generatepgm.PGMGenerator()

for bulb in generator.bulbs:
    generator.set_bulb(bulb["id"], [255, 255, 0]) 
    generator.draw_frame()


generator.generate_pgm("websim/signs/uka23/pgms", "bulbByBulb")
```
This is necessary for creating a python sequence:
```
import sys
import os
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))
import generatepgm
generator = generatepgm.PGMGenerator()
```
To set a specific bulb, use `generator.set_bulb("bulb id", "color")`

To draw n number of frames use `generator.draw_frame()`

To generate a pgm file, use `generator.generate_pgm("target location", "filename")`
## Step 3: Run the sequence
The websim development mode will find your python script if you save it in the scripts folder.
### Note:
It is recommended to run python programs in a virutal environment (.venv) from the base folder to avoid dependency issues and "file not found" errors.
