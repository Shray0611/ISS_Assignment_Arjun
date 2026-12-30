#Else only executes if there is no exception in the try block.
try:
    a = 10
    b = 2
    result = a / b

except ZeroDivisionError:
    print("Cannot divide by zero")

else:
    print("Result:", result)

#Finally block will always execute regardless of whether an exception occurred or not
try:
    a = 10
    b = 0
    result = a / b

except ZeroDivisionError:
    print("Cannot divide by zero")

finally:
    print("Program execution completed")

#Else and finally together
try:
    a = int(input("Enter first number: "))
    b = int(input("Enter second number: "))
    result = a / b

except ValueError:
    print("Enter valid numbers")

except ZeroDivisionError:
    print("Cannot divide by zero")

else:
    print("Result:", result)

finally:
    print("Execution finished")