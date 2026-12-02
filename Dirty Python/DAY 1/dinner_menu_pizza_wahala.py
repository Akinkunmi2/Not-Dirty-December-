numberOfInterestedPeople = int(input("How many Number of people is interested in eating pizza = "))

pizzaType = input("pizza type: ")
pizzaType = pizzaType.lower()

pizzaRemainder = 0
numberOfSlices = 0
pricePerSlice = 0
pizzaPack = 0
total = 0
pizzaLeft = 0

if (pizzaType == "odogwu"):
    numberOfSlices = 12
    pricePerSlice = 5200
    pizzaPack = numberOfInterestedPeople // numberOfSlices
    pizzaRemainder = numberOfInterestedPeople % numberOfSlices

    if (pizzaRemainder != 0):
        pizzaPack = pizzaPack + 1

    pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople
    total = pizzaPack * pricePerSlice
    print("Number of boxes of pizza to buy = ", pizzaPack, "boxes")
    print("Number left over slices after serving = ", pizzaLeft)
    print("Price = ", total)

elif (pizzaType == "big boys"):
    numberOfSlices = 8
    pricePerSlice = 4000
    pizzaPack = numberOfInterestedPeople // numberOfSlices
    pizzaRemainder = numberOfInterestedPeople % numberOfSlices

    if (pizzaRemainder != 0):
        pizzaPack = pizzaPack + 1

    pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople
    total = pizzaPack * pricePerSlice
    print("Number of boxes of pizza to buy = ", pizzaPack, "boxes")
    print("Number left over slices after serving = ", pizzaLeft)
    print("Price = ", total)

elif (pizzaType == "small money"):
    numberOfSlices = 6
    pricePerSlice = 2900
    pizzaPack = numberOfInterestedPeople // numberOfSlices
    pizzaRemainder = numberOfInterestedPeople % numberOfSlices

    if (pizzaRemainder != 0):
        pizzaPack = pizzaPack + 1

    pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople
    total = pizzaPack * pricePerSlice
    print("Number of boxes of pizza to buy = ", pizzaPack, "boxes")
    print("Number left over slices after serving = ", pizzaLeft)
    print("Price = ", total)

elif (pizzaType == "sapa size"):
    numberOfSlices = 4
    pricePerSlice = 2500
    pizzaPack = numberOfInterestedPeople // numberOfSlices
    pizzaRemainder = numberOfInterestedPeople % numberOfSlices

    if (pizzaRemainder != 0):
        pizzaPack = pizzaPack + 1

    pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople
    total = pizzaPack * pricePerSlice
    print("Number of boxes of pizza to buy = ", pizzaPack, "boxes")
    print("Number left over slices after serving = ", pizzaLeft)
    print("Price = ", total)

else:
    print("invalid")
