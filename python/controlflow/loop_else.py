for i in range(1, 6):
    print(i)
else:
    print("Loop completed")

for i in range(1, 6): #Loop completed will not be printed as loop is terminated by break
    if i == 3:
        break
    print(i)
else:
    print("Loop completed")


#while-else
i = 1     
while i <= 3:
    print(i)
    i += 1
else:
    print("While loop completed")