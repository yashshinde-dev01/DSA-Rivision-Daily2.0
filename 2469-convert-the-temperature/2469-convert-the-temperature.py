class Solution(object):
    def convertTemperature(self, celsius):
       lst=[]
       Kelvin = celsius + 273.15
       Fahrenheit = celsius * 1.80 + 32.00
       lst.append(Kelvin)
       lst.append(Fahrenheit)
       return lst
        