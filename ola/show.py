import array
import time
from ola.ClientWrapper import ClientWrapper

def DmxSent(state):
        wrapper.Stop()


def initialize():
        universe = 0
        data = array.array('B', [0] * 255)
        wrapper = ClientWrapper()
        client = wrapper.Client()

def send_data():
	client.SendDmx(universe, data, DmxSent)
	wrapper.Run()

while True:
        data = array.array('B', [0] * 255)
        for i in range(len(data) - 1):
                if i % 3 == 0:
                        data[i] = 255
        send_data()
        time.sleep(1)
        data = array.array('B', [0]*255)
        for i in range(len(data) - 1):
                if (i + 2)% 3 == 0:
                        data[i] = 255
        send_data()
        time.sleep(1)
