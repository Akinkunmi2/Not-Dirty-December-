def logistic_service(successfulDelivery, amountPerParcel):
	wages = 0
	if (successfulDelivery >= 70):
 		wages = successfulDelivery * 500 +  5000


		
	elif(successfulDelivery >= 60 ):

		wages = successfulDelivery * 250 + 5000

		
	elif(successfulDelivery >= 50 ):

		wages = successfulDelivery * 200 + 5000

	

	else:
		wages = successfulDelivery *  amountPerParcel + 5000
	
	return wages

	



delivery = int(input("HOW many Successful Delivery did u make today: "))



print(logistic_service(delivery, 160))


