#!/usr/bin/env python3
import sys

def read_pgm(filename):
    with open(filename, "r") as f:
        # Magic number
        magic = f.readline().strip()
        if magic != "P2":
            raise ValueError("Only ASCII PGM (P2) supported")

        # Skip comments
        line = f.readline().strip()
        while line.startswith("#"):
            line = f.readline().strip()

        # Width, height
        width, height = map(int, line.split())

        # Max gray value
        maxval = int(f.readline().strip())

        # Pixel values
        data = []
        for line in f:
            if line.strip():
                data.extend(map(int, line.split()))

    if len(data) != width * height:
        raise ValueError(f"File {filename} does not match expected size {width}x{height}")

    return width, height, maxval, data

def write_pgm(filename, width, height, maxval, data):
    with open(filename, "w") as f:
        f.write("P2\n")
        f.write(f"{width} {height}\n")
        f.write(f"{maxval}\n")
        for i, val in enumerate(data):
            f.write(f"{val} ")
            if (i + 1) % width == 0:
                f.write("\n")

def insert_frame(basefile, insertfile, outfile, n):
    bw, bh, bmax, bdata = read_pgm(basefile)
    iw, ih, imax, idata = read_pgm(insertfile)

    if iw != bw:
        raise ValueError("Inserted frame must match base width")

    if imax != bmax:
        raise ValueError("Maxval mismatch between base and insert file")

    # Break base into frames
    base_frames = [bdata[i*bw:(i+1)*bw] for i in range(bh)]
    insert_frames = [idata[i*iw:(i+1)*iw] for i in range(ih)]

    # Insert frames at position n
    if n < 0 or n > bh:
        raise IndexError(f"Frame index {n} out of range (0–{bh})")

    new_frames = base_frames[:n] + insert_frames + base_frames[n:]

    # Flatten back to pixel list
    new_data = [val for frame in new_frames for val in frame]

    write_pgm(outfile, bw, bh + ih, bmax, new_data)

if __name__ == "__main__":
    

    basefile = sys.argv[1]
    insertfile = sys.argv[2]
    outfile = sys.argv[3]
    n = int(sys.argv[4])

    insert_frame(basefile, insertfile, outfile, n)
