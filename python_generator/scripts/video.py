from PIL import Image
import sys
import os
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))
import generatepgm
from moviepy import VideoFileClip
from image import draw_frame_from_image

def create_video_pgm(generator, video_path, start_time, end_time):
    clip = VideoFileClip(video_path)
    # Capture frames from start_time to end_time
    t = start_time
    while t < end_time:
        frame = clip.get_frame(t)
        img = Image.fromarray(frame)
        img.save(f"python_generator/images/temp_frame.png")
        draw_frame_from_image(generator, f"temp_frame.png", amount=1)
        os.remove(f"python_generator/images/temp_frame.png")
        t += 1/20  # Assuming 20 FPS
    generator.generate_pgm("python_generator/scripts/uka25/pgms", "video_test")
    return 0

if __name__ == "__main__":
    generator = generatepgm.PGMGenerator()
    video_path = "python_generator/videos/nggyu.mp4"
    create_video_pgm(generator, video_path, start_time=0, end_time=20)
    