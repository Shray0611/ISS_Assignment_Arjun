for i in range(5): #Loop will iterate 5 times from 0 to 4  
    print(i)

for i in range(1, 6):
    print(i)

for i in range(2, 11, 2): #Loop will iterate from 2 to 10 with a step of 2
    print(i)

students = ["Arjun", "Rahul", "Priya"]
for name in students:
    print(name)

name = "Python"
for char in name:
    print(char)

for index, name in enumerate(students): #Provides both index and value of the list
    print(index, name)

