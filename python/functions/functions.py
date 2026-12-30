# Defining a function
def greet():
    print("Hello Arjun!")
    print("Welcome to Python")

# Calling the function
greet()

def student_details():
    name = "Arjun"
    age = 21
    college = "VESIT"

    print("Name:", name)
    print("Age:", age)
    print("College:", college)

student_details()

#Function calling another function
def greet():
    print("Hello!")

def welcome():
    greet()
    print("Welcome to ISS!")

welcome()

