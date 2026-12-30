#Args - The arguments are received as a tuple.
def add(*numbers):
    print(numbers)
    total = 0
    for num in numbers:
        total += num
    return total

print(add(10, 20))
print(add(10, 20, 30))
print(add(10, 20, 30, 40))

#kwargs - The arguments are received as a dictionary.
def student(**details):
    print(details)
    for key, value in details.items():
        print(key, ":", value)
student(
    name="Arjun",
    age=21,
    college="VESIT",
    cgpa=9.9
)

def display(*args, **kwargs):
    print("Positional arguments:", args)
    print("Keyword arguments:", kwargs)
display(10, 20, 30, name="Arjun", age=21)



