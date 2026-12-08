from pathlib import Path
from . import ws
from ..frame_rate import FrameRateController
from ..pgm import PGMReader
import subprocess
import time
import os

kotlin_script_dir = "generator/src/kotlin/darkness/generator/scripts/uka25/"
python_script_dir = "python_generator/scripts/"
kotlin_dir = Path(kotlin_script_dir)
python_dir = Path(python_script_dir)


SIGN="uka25"
SCRIPTS_BASE_DIR = Path(Path.cwd(), "generator/src/kotlin/darkness/generator/scripts/")
OUTPUT_DIR_INSIDE_GENERATOR = "output"
OUTPUT_DIR = Path(Path.cwd(), "generator", OUTPUT_DIR_INSIDE_GENERATOR)
SCRIPTS_DIR = Path(python_script_dir)
STARTUP_DELAY = 2


ws.start()


frc = FrameRateController(20)
last_script_selected = None
while True:
    # Send a blank frame to make the sign go dark
    ws.broadcast(bytes(512))

    # If the script has been deleted remove the reference
    if last_script_selected and not last_script_selected.exists():
        last_script_selected = None

    scripts = (
    [s for s in kotlin_dir.glob('*.kt') if s.name != 'BaseScript.kt'] +
    [s for s in python_dir.glob('*.py') if s.name != '__init__.py']
    )
    scripts = sorted(scripts, key=lambda s: s.stem)

    print("Select script to run or action:")
    for i, script in enumerate(scripts):
        # Show which folder the script is from
        location = "kt" if script.suffix == ".kt" else "py"
        print(f"[{i: >2}] {script.stem} ({location})")

    print("[ R] refresh")
    print("[ D] set startup delay")
    print("[ Q] exit")

    print("Enter number/action", end="")
    if last_script_selected:
        print(f" or press enter to run the \"{last_script_selected.stem}\" script again", end="")

    cmd = input(": ").strip().upper()
    if cmd == "R":
        continue
    elif cmd == "D":
        stime = input("How many seconds should we wait for? ").strip()
        try:
            STARTUP_DELAY = int(stime)
            print(f"Startup delay set to {STARTUP_DELAY} seconds")
        except:
            print("Invalid startup delay.")
        continue
    elif cmd == "Q":
        print("Exiting...")
        exit(0)

    run_script = None
    if cmd == "":
        if last_script_selected is None:
            print("Invalid option")
            continue
        run_script = last_script_selected
    elif cmd.isnumeric():
        script_num = int(cmd)
        if script_num < 0 or script_num >= len(scripts):
            print("Script index out of range")
            continue
        run_script = scripts[script_num]

    if not run_script:
        print("No script selected...")
        continue

    last_script_selected = run_script
    script_name = run_script.stem
    print(f"Selected script \"{script_name}\"")
    print("Building...")

    if run_script.suffix == ".kt": # Kotlin script
        # Spawn the gradle build process
        gradlew = "./gradlew"
        if os.name == 'nt':
            # Override to bat file if windows
            gradlew = "gradlew.bat"

        # Make sure that the output directory exists
        if OUTPUT_DIR.is_file():
            raise Exception(f"{OUTPUT_DIR} exists but is a file; it needs to be a directory")
        elif not OUTPUT_DIR.is_dir():
            os.mkdir(OUTPUT_DIR)

        # illegal-access=permit thingy is a workaround for openjdk 16/17 for kotlin
        res = subprocess.run(f"{gradlew} -Dkotlin.daemon.jvm.options=--illegal-access=permit :generator:run --args=\"{SIGN} '{script_name}' {OUTPUT_DIR_INSIDE_GENERATOR}\"", shell=True)
        if res.returncode != 0:
            print("Build failed! check compile log for errors")
            input("press enter to continue:")
        
    elif run_script.suffix == ".py": # Python script
        # Python generator script
        # Assumes the script outputs the PGM file to OUTPUT_DIR with the correct name
        if OUTPUT_DIR.is_file():
            raise Exception(f"{OUTPUT_DIR} exists but is a file; it needs to be a directory")
        elif not OUTPUT_DIR.is_dir():
            os.mkdir(OUTPUT_DIR)

        # Run the Python script
        res = subprocess.run(
            f"python {run_script} {OUTPUT_DIR} {script_name}",
            shell=True
        )
        if res.returncode != 0:
            print("Python script failed! Check output for errors")
            input("press enter to continue:")
            continue

    else:
        print("Unsupported script type.")
        continue

    print("Build completed!")
    print(f"Starting in {STARTUP_DELAY} seconds")
    time.sleep(STARTUP_DELAY)
    print("Starting script")

    pgm_path = Path(OUTPUT_DIR, f"{script_name}.pgm")
    if not pgm_path.exists():
        print("For some reason the generated PGM file does not exist. Error!")
        input("press enter to continue:")
        continue


    pgm = PGMReader(pgm_path)
    frc.reset()
    for frame_index, frame in pgm.frames():
        ws.broadcast(frame)
        frc.next_frame()

