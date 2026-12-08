import array
from ola.ClientWrapper import ClientWrapper

def DmxSent(state):
        wrapper.Stop()

universe = 0
data = array.array('B', [0]*255)

for i in range(len(data) - 1):
        if (i) % 3 == 0 or (i+2)%3 ==0:
        	data[i] = 255

wrapper = ClientWrapper()
client = wrapper.Client()
client.SendDmx(universe, data, DmxSent)
wrapper.Run()


