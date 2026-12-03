secret_number = 154

while(True):
	
	number_guess = int(input("Guess the correct number: "))
	if(number_guess == secret_number):
		print("Correct! you win")
		break
	if(number_guess < secret_number):
		print("Too low")
		continue
	else:
		print("Too High")
		continue

