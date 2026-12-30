#basic
try:
    num = int(input("Enter a number: "))
    print(num)
except:
    print("Something went wrong")

#Handling specific exception
try:
    a = int(input("Enter first number: "))
    b = int(input("Enter second number: "))
    result = a / b
    print(result)

except ValueError:
    print("Please enter valid numbers")

except ZeroDivisionError:
    print("Cannot divide by zero")


#Multiple exceptions
try:
    numbers = [10, 20, 30]
    index = int(input("Enter index: "))
    print(numbers[index])
  
except (ValueError, IndexError):
    print("Invalid input or index")

#Using as to get exception details
try:
    num = int("hello")
except ValueError as e:
    print("Error:", e)

