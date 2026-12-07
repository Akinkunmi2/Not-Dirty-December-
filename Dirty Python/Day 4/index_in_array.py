
userNumber = int(input("What number are u searching for in the array(1-9): "))


numbers = [1,2,3,4,5,6,7,8,9]
length = len(numbers)

for index in range(length):
		if(userNumber == numbers[index]):
			print("The index of " , userNumber ," in the array is " , index)
			break

if(userNumber != numbers[index]):
			print(-1)













