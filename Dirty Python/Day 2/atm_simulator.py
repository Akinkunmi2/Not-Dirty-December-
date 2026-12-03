
balance = 1000

while True:
	print("""
	===== ATM OPTIONS =======
	1. deposit
	2. withdraw
	3. checkbalance
	0. exit

""")
	option = int(input("Enter option(0-3): "))


	match(option):
		case 1:
			deposit = int(input("Enter amount to deposit: "))
			balance = balance + deposit
			print("Your new balance is " , balance)
		case 2:
		 	withdraw = int(input("Enter amount to withdraw: "))
		 	if(withdraw > balance):
		 		console.log("Insufficient fund")
		 	else:
		 		balance = balance - withdraw
		 		print("Your balance is " , balance)


	
		case 3:
			print(" Your Balance is " , balance)
	
		case 0:
			break
																																																											









