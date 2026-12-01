
userNumber = 0
space = ""

while userNumber != 22:
    userNumber = int(input("Enter a number(1-15): "))
    if userNumber == 22:
        break
    if userNumber < 1 or userNumber > 15:
        print("Invalid number!!!")
        continue
    for count in range(userNumber):
        space += "*"
    space += "\n"

print(space)

