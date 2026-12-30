#Raise with try-except
age = 15
try:
    age = int(input("Enter age: "))

    if age < 18:
        raise ValueError("Age must be at least 18")

    print("Eligible to vote")

except ValueError as e:
    print("Error:", e)

#Rasing inside function
def divide(a, b):
    if b == 0:
        raise ZeroDivisionError("Denominator cannot be zero")
    return a / b

try:
    print(divide(10, 0))

except ZeroDivisionError as e:
    print(e)