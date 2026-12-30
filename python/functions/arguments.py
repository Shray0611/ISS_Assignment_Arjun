#single argument
def greet(name):
    print(f"Hello {name}!")
    print("Welcome to Python")

#multiple arguments
def student(name, age, college):
    print(f"Name: {name}")
    print(f"Age: {age}")
    print(f"College: {college}")
student("Arjun", 21, "VESIT")

#Keyword arguments - order does not matter when using keyword arguments
def student(name, age):
    print(name)
    print(age)
student(age=21, name="Arjun")

#Default arguments - if no value is provided for the argument, the default value will be used
def greet(name="Student"):
    print(f"Hello {name}!")
greet()
greet("Arjun")

