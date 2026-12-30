#Implicit conversion
a = 10       # int
b = 5.5      # float
result = a + b

print(result)
print(type(result))

#Explicit conversion
a = "100"
b = int(a)

print(b)
print(type(b))

#int to float
a = 10
print(float(a))

#float to int
b = 10.8
print(int(b))

#int to string
c = 100
print(str(c))

#string to integer
d = "500"
print(int(d))

#integer to boolean
e = 1
print(bool(e))

#list to tuple
numbers = [10, 20, 30]
print(tuple(numbers))

#tuple to list
values = (10, 20, 30)
print(list(values))

#list to set
items = [1, 2, 2, 3]
print(set(items))

name = input("Enter your name: ")
age = int(input("Enter your age: "))
print(f"My name is {name}")
print(f"My age is {age}")

