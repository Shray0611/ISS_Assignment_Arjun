#prints but doesnt return anything
def add(a, b):
    print(a + b)
result = add(10, 20)
print(result)

#Function that returns a value
def add(a, b):
    return a + b

result = add(10, 20)
print(result)

def calculate(a, b):
    addition = a + b
    subtraction = a - b
    multiplication = a * b
    return addition, subtraction, multiplication

x, y, z = calculate(20, 10)
print("Addition:", x)
print("Subtraction:", y)
print("Multiplication:", z)

#Returns makes the function exit
def check():
    print("First statement")
    return
    print("Second statement")
check()




