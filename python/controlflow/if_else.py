#if statement
age = 21
if age >= 18:
    print("You are eligible to vote")

#if-else statement
age = 16

if age >= 18:
    print("Eligible to vote")
else:
    print("Not eligible to vote")


#elif statement/ladder
marks = 85

if marks >= 90:
    print("Grade A")
elif marks >= 75:
    print("Grade B")
elif marks >= 50:
    print("Grade C")
else:
    print("Fail")


#Nested if statement
age = 21
has_id = True

if age >= 18:
    if has_id:
        print("Entry allowed")
    else:
        print("ID required")
else:
    print("Entry not allowed")



#Logical operators
age = 21
has_id = True
#1 - AND
if age >= 18 and has_id:
    print("Allowed")

#2- OR
if age >= 18 or has_id:
    print("Condition satisfied")

#3NOT
if not False:
    print("True")