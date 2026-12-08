import array
from ola.ClientWrapper import ClientWrapper

def DmxSent(state):
        wrapper.Stop()



universe = 0
data = array.array('B', [0]*255)

for i in range(len(data) - 1):
        data[i] = 255

wrapper = ClientWrapper()
client = wrapper.Client()

def send_data():
	client.SendDmx(universe, data, DmxSent)
	wrapper.Run()




